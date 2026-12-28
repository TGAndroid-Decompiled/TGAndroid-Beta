package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ne2 {
    public static int R;
    public oe2 A;
    public boolean B;
    public j5 C;
    public boolean E;
    public int F;
    public long I;
    public cic J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public a1c b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public oe2 z;
    public xo6 d = new xo6();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final HashSet n = new HashSet();
    public final ArrayList o = new ArrayList();
    public final SparseArray p = new SparseArray();
    public final SparseArray q = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final ie2 D = new ie2(this, (byte) 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final xo6 P = new xo6();
    public final o1 Q = new o1(this, (byte) 21);

    public static boolean E(d1c d1cVar, boolean z, ne2 ne2Var) {
        VoIPService sharedInstance;
        oe2 oe2Var;
        if (d1cVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (d1cVar.self) {
            if (sharedInstance.getVideoState(z) != 2) {
                return false;
            }
            return true;
        }
        oe2 oe2Var2 = ne2Var.A;
        if ((oe2Var2 != null && oe2Var2.a == d1cVar) || (((oe2Var = ne2Var.z) != null && oe2Var.a == d1cVar) || ne2Var.d.f(xa7.G1(d1cVar.peer)) != null)) {
            if (z) {
                if (d1cVar.presentation == null) {
                    return false;
                }
                return true;
            } else if (d1cVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(e1c e1cVar, e1c e1cVar2) {
        if (e1cVar == null) {
            if (e1cVar2 != null) {
                return false;
            }
            return true;
        }
        if (e1cVar2 != null && TextUtils.equals(e1cVar.endpoint, e1cVar2.endpoint) && e1cVar.source_groups.size() == e1cVar2.source_groups.size()) {
            int size = e1cVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                f1c f1cVar = e1cVar.source_groups.get(i);
                f1c f1cVar2 = e1cVar2.source_groups.get(i);
                if (TextUtils.equals(f1cVar.semantics, f1cVar2.semantics) && f1cVar.sources.size() == f1cVar2.sources.size()) {
                    int size2 = f1cVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (f1cVar2.sources.contains(f1cVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        a1c a1cVar = this.b;
        if (a1cVar.participants_count <= 0 && !a1cVar.rtmp_stream && !k()) {
            return false;
        }
        return true;
    }

    public final void B() {
        ArrayList<d1c> arrayList;
        ArrayList arrayList2;
        d1c d1cVar;
        int i;
        String str;
        int size;
        String str2;
        oe2 oe2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        tub O0 = gj7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = pe2.w(14, O0);
        oe2 oe2Var2 = this.A;
        if (oe2Var2 != null) {
            arrayList3.add(oe2Var2);
        }
        final long i3 = i();
        VoIPService.getSharedInstance();
        d1c d1cVar2 = (d1c) this.d.f(i3);
        this.x = true;
        int i4 = 0;
        this.y = 0;
        int i5 = 0;
        boolean z2 = false;
        while (true) {
            arrayList = this.e;
            int size2 = arrayList.size();
            arrayList2 = this.o;
            if (i5 >= size2) {
                break;
            }
            d1c d1cVar3 = arrayList.get(i5);
            boolean E = E(d1cVar3, false, this);
            boolean E2 = E(d1cVar3, true, this);
            if (!d1cVar3.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(fj3.n(d1cVar3.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (!E && !E2) {
                if (d1cVar3.self || !this.x || (d1cVar3.video == null && d1cVar3.presentation == null)) {
                    d1cVar3.videoIndex = 0;
                }
            } else {
                if (this.x) {
                    if (d1cVar3.videoIndex == 0) {
                        if (d1cVar3.self) {
                            d1cVar3.videoIndex = Integer.MAX_VALUE;
                        } else {
                            int i6 = R + 1;
                            R = i6;
                            d1cVar3.videoIndex = i6;
                        }
                    }
                } else {
                    d1cVar3.videoIndex = 0;
                }
                z2 = true;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r9, java.lang.Object r10) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.le2.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception unused) {
        }
        if (arrayList.isEmpty()) {
            d1cVar = null;
        } else {
            d1cVar = (d1c) h50.g(1, arrayList);
        }
        char c2 = 2;
        if ((E(d1cVar, false, this) || E(d1cVar, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!pe2.w(14, O0) || d1cVar.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                d1c d1cVar4 = arrayList.get(i7);
                char c3 = c2;
                if (d1cVar4.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(d1cVar4, false);
                    c = c3;
                    z = z2;
                    this.d.l(xa7.G1(d1cVar4.peer));
                    i2 = 5000;
                    arrayList.remove(5000);
                }
                i8++;
                z2 = z;
                i7 = i2;
                c2 = c;
            }
        }
        boolean z3 = z2;
        d();
        if (!this.x && z3 && (oe2Var = this.z) != null) {
            arrayList3.add(oe2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            d1c d1cVar5 = arrayList.get(i10);
            if (this.x && d1cVar5.videoIndex != 0) {
                boolean z4 = d1cVar5.self;
                HashMap hashMap = this.i;
                if (!z4 && E(d1cVar5, true, this) && E(d1cVar5, false, this)) {
                    oe2 oe2Var3 = (oe2) hashMap.get(d1cVar5.videoEndpoint);
                    if (oe2Var3 == null) {
                        oe2Var3 = new oe2(d1cVar5, false);
                        hashMap.put(d1cVar5.videoEndpoint, oe2Var3);
                    } else {
                        oe2Var3.a = d1cVar5;
                        oe2Var3.b = false;
                    }
                    oe2 oe2Var4 = (oe2) hashMap.get(d1cVar5.presentationEndpoint);
                    if (oe2Var4 == null) {
                        oe2Var4 = new oe2(d1cVar5, true);
                    } else {
                        oe2Var4.a = d1cVar5;
                        oe2Var4.b = true;
                    }
                    arrayList3.add(oe2Var3);
                    if (oe2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(oe2Var4);
                    if (oe2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (d1cVar5.self) {
                    if (E(d1cVar5, true, this)) {
                        arrayList3.add(new oe2(d1cVar5, true));
                    }
                    if (E(d1cVar5, false, this)) {
                        arrayList3.add(new oe2(d1cVar5, false));
                    }
                } else {
                    boolean E3 = E(d1cVar5, true, this);
                    if (E3) {
                        str = d1cVar5.presentationEndpoint;
                    } else {
                        str = d1cVar5.videoEndpoint;
                    }
                    oe2 oe2Var5 = (oe2) hashMap.get(str);
                    if (oe2Var5 == null) {
                        oe2Var5 = new oe2(d1cVar5, E3);
                        if (E3) {
                            str2 = d1cVar5.presentationEndpoint;
                        } else {
                            str2 = d1cVar5.videoEndpoint;
                        }
                        hashMap.put(str2, oe2Var5);
                    } else {
                        oe2Var5.a = d1cVar5;
                        oe2Var5.b = E3;
                    }
                    arrayList3.add(oe2Var5);
                    if (oe2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            } else {
                arrayList4.add(d1cVar5);
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            d1c d1cVar6 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(fj3.n(d1cVar6.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                d1c d1cVar7 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(fj3.n(d1cVar7.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                d1c d1cVar8 = arrayList.get(i4);
                i4++;
                long n = fj3.n(d1cVar8.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (!mg5.t5 && arrayList3.size() % 2 == 1) {
            arrayList3.add((oe2) arrayList3.remove(i9));
        }
    }

    public final void C(int i, String str) {
        boolean z;
        this.w = !this.w;
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.start = this.w;
        if (str != null) {
            tLMethod.title = str;
            tLMethod.flags |= 2;
        }
        if (i == 1 || i == 2) {
            tLMethod.flags |= 4;
            tLMethod.video = true;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod.video_portrait = z;
        }
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new je2(this, (byte) 2));
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
    }

    public final void a(long j) {
        if (this.d.f(j) == null) {
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.n;
            if (!hashSet.contains(valueOf)) {
                hashSet.add(Long.valueOf(j));
                this.j.add(Long.valueOf(j));
                this.o.remove(Long.valueOf(j));
                B();
                yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final void b(boolean z) {
        boolean z2;
        long i = i();
        if (this.d.h(i) < 0) {
            ?? tLObject = new TLObject();
            tLObject.peer = this.J;
            tLObject.muted = true;
            tLObject.self = true;
            tLObject.video_joined = this.b.can_start_video;
            tub O0 = gj7.w1(this.C.a).O0(Long.valueOf(this.c));
            if (this.b.join_muted && !pe2.w(14, O0)) {
                z2 = false;
            } else {
                z2 = true;
            }
            tLObject.can_self_unmute = z2;
            tLObject.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (pe2.w(14, O0) || !pe2.T(O0) || O0.megagroup || tLObject.can_self_unmute) {
                tLObject.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            int i2 = (i > 0L ? 1 : (i == 0L ? 0 : -1));
            j5 j5Var = this.C;
            if (i2 > 0) {
                rzc c2 = gj7.w1(j5Var.a).c2(i);
                if (c2 != null) {
                    tLObject.about = c2.about;
                }
            } else {
                vub P0 = gj7.w1(j5Var.a).P0(-i);
                if (P0 != null) {
                    tLObject.about = P0.about;
                }
            }
            this.d.k(i, tLObject);
            this.e.add(tLObject);
            B();
            if (z) {
                yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
            }
        }
    }

    public final boolean c() {
        VoIPService sharedInstance;
        if (!this.x || (((sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall != this || (sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(true) != 2)) && this.y >= this.b.unmuted_video_limit)) {
            return false;
        }
        return true;
    }

    public final void d() {
        boolean z = this.E;
        ie2 ie2Var = this.D;
        if (z) {
            nm.r(ie2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            d1c d1cVar = (d1c) arrayList.get(i2);
            int i3 = currentTime - d1cVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(d1cVar.date, d1cVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            nm.i3(ie2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (y21.a) {
                tg4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (!this.H.isEmpty()) {
            ie2 ie2Var = new ie2(this, (byte) 3);
            this.M = ie2Var;
            nm.i3(ie2Var, 1000L);
        }
    }

    public final void f() {
        if (this.z != null) {
            return;
        }
        ?? tLObject = new TLObject();
        ?? tLObject2 = new TLObject();
        tLObject.peer = tLObject2;
        tLObject2.channel_id = this.c;
        tLObject.muted = true;
        e1c e1cVar = new e1c();
        tLObject.video = e1cVar;
        e1cVar.paused = true;
        e1cVar.endpoint = "";
        this.z = new oe2(tLObject, false);
    }

    public final void g(List list) {
        d1c d1cVar;
        if (this.B && this.A != null) {
            return;
        }
        oe2 oe2Var = this.A;
        if (oe2Var != null) {
            d1cVar = oe2Var.a;
        } else {
            d1cVar = new TLObject();
        }
        ?? tLObject = new TLObject();
        d1cVar.peer = tLObject;
        tLObject.channel_id = this.c;
        d1cVar.video = new e1c();
        f1c f1cVar = new f1c();
        f1cVar.semantics = "SIM";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f1cVar.sources.add(Integer.valueOf(((i1c) it.next()).channel));
        }
        d1cVar.video.source_groups.add(f1cVar);
        d1cVar.video.endpoint = "unified";
        d1cVar.videoEndpoint = "unified";
        this.A = new oe2(d1cVar, false);
        B();
        nm.h3(new ie2(this, (byte) 0));
    }

    public final h4c h(boolean z) {
        a1c a1cVar = this.b;
        if (a1cVar == null) {
            return null;
        }
        if (z) {
            if (a1cVar.invite_link == null) {
                return null;
            }
            ?? tLObject = new TLObject();
            tLObject.slug = (String) mq1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        a1c a1cVar2 = this.b;
        tLObject2.id = a1cVar2.id;
        tLObject2.access_hash = a1cVar2.access_hash;
        return tLObject2;
    }

    public final long i() {
        cic cicVar = this.J;
        if (cicVar != null) {
            return xa7.G1(cicVar);
        }
        return b6f.h(this.C.a).e();
    }

    public final boolean k() {
        if ((this.b.flags & 128) != 0) {
            return true;
        }
        return false;
    }

    public final void l(boolean z) {
        int i;
        if (z) {
            if (!this.v) {
                this.t = false;
                this.s = null;
            } else {
                return;
            }
        }
        if (!this.t && this.e.size() <= 5000) {
            if (z) {
                this.v = true;
            }
            this.u = true;
            e8e e8eVar = new e8e();
            e8eVar.call = h(this.a);
            String str = this.s;
            if (str == null) {
                str = "";
            }
            e8eVar.offset = str;
            if (this.a) {
                i = gj7.w1(this.C.a).r4.M3.f();
            } else {
                i = 20;
            }
            e8eVar.limit = i;
            ConnectionsManager.getInstance(this.C.a).sendRequest(e8eVar, new lk1(this, z, e8eVar, (byte) 1));
        }
    }

    public final void m(ArrayList arrayList, boolean z, hu0 hu0Var) {
        HashSet hashSet;
        if (z) {
            hashSet = this.K;
        } else {
            hashSet = this.L;
        }
        HashSet hashSet2 = hashSet;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            if (hashSet2.contains(arrayList.get(i))) {
                arrayList.remove(i);
                i--;
                size--;
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int i2 = this.F + 1;
        this.F = i2;
        this.G.add(Integer.valueOf(i2));
        hashSet2.addAll(arrayList);
        e8e e8eVar = new e8e();
        e8eVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                e8eVar.ids.add(gj7.w1(this.C.a).n1(longValue));
            } else {
                e8eVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        e8eVar.offset = "";
        e8eVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(e8eVar, new vv0(this, i2, hu0Var, arrayList, hashSet2, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        d1c d1cVar;
        boolean z2;
        d1c d1cVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        d1c d1cVar3 = (d1c) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        xo6 xo6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            xo6 xo6Var2 = this.d;
            if (m != 0) {
                this.d = new xo6();
                xo6Var = xo6Var2;
            } else {
                xo6Var2.b();
            }
            arrayList2.clear();
            this.p.clear();
            this.q.clear();
            this.r.clear();
            this.G.clear();
        }
        this.s = str2;
        if (arrayList.isEmpty() || TextUtils.isEmpty(this.s)) {
            this.t = true;
        }
        if (TextUtils.isEmpty(str)) {
            a1c a1cVar = this.b;
            a1cVar.version = i;
            a1cVar.participants_count = i2;
            if (y21.a) {
                h50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        yv7.f(this.C.a).k(yv7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 == size) {
                if (z && d1cVar3 != null && !z4) {
                    d1cVar = d1cVar3;
                    z4 = z4;
                } else {
                    z2 = z3;
                    i3++;
                    z3 = z2;
                    z4 = z4;
                }
            } else {
                d1cVar = (d1c) arrayList.get(i3);
                z4 = z4;
                if (d1cVar.self) {
                    z4 = true;
                }
            }
            d1c d1cVar4 = (d1c) this.d.f(xa7.G1(d1cVar.peer));
            if (d1cVar4 != null) {
                arrayList2.remove(d1cVar4);
                o(d1cVar4, z3);
                if (d1cVar4.self) {
                    max2 = d1cVar4.active_date;
                    d1cVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(d1cVar.active_date, d1cVar4.active_date);
                    d1cVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != d1cVar.lastVisibleDate) {
                    d1cVar.active_date = max2;
                }
            } else if (xo6Var != null && (d1cVar2 = (d1c) xo6Var.f(xa7.G1(d1cVar.peer))) != null) {
                if (d1cVar2.self) {
                    max = d1cVar2.active_date;
                    d1cVar.lastTypingDate = max;
                } else {
                    max = Math.max(d1cVar.active_date, d1cVar2.active_date);
                    d1cVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != d1cVar.lastVisibleDate) {
                    d1cVar.active_date = max;
                } else {
                    d1cVar.active_date = d1cVar2.active_date;
                }
                this.d.k(xa7.G1(d1cVar.peer), d1cVar);
                arrayList2.add(d1cVar);
                o(d1cVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(xa7.G1(d1cVar.peer), d1cVar);
            arrayList2.add(d1cVar);
            o(d1cVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        yv7 f = yv7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(yv7.x2, objArr);
        x();
    }

    public final void o(d1c d1cVar, boolean z) {
        e1c e1cVar;
        SparseArray sparseArray;
        int i;
        int i2 = d1cVar.source;
        SparseArray sparseArray2 = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray2.put(i2, d1cVar);
            } else {
                sparseArray2.remove(i2);
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                e1cVar = d1cVar.video;
            } else {
                e1cVar = d1cVar.presentation;
            }
            if (e1cVar != null) {
                if ((e1cVar.flags & 2) != 0 && (i = e1cVar.audio_source) != 0) {
                    if (z) {
                        sparseArray2.put(i, d1cVar);
                    } else {
                        sparseArray2.remove(i);
                    }
                }
                if (i3 == 0) {
                    sparseArray = this.q;
                } else {
                    sparseArray = this.r;
                }
                int size = e1cVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    f1c f1cVar = e1cVar.source_groups.get(i4);
                    int size2 = f1cVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = f1cVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray.put(intValue, d1cVar);
                        } else {
                            sparseArray.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = e1cVar.endpoint;
                    if (i3 == 0) {
                        d1cVar.videoEndpoint = str;
                    } else {
                        d1cVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    d1cVar.videoEndpoint = null;
                } else {
                    d1cVar.presentationEndpoint = null;
                }
            }
        }
    }

    public final void p(a1c a1cVar) {
        boolean z;
        if (this.b.version < a1cVar.version) {
            this.s = null;
            l(true);
        }
        goe.a(this.b, a1cVar);
        this.b = a1cVar;
        d1c d1cVar = (d1c) this.d.f(i());
        if (this.b.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(mvc mvcVar, boolean z) {
        int i;
        long j;
        e1c e1cVar;
        String str;
        String str2;
        String str3;
        String str4;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = mvcVar.participants.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                } else if (mvcVar.participants.get(i2).versioned) {
                    int i3 = this.b.version;
                    int i4 = i3 + 1;
                    int i5 = mvcVar.version;
                    if (i4 < i5) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (y21.a) {
                            h50.q(mvcVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(mvcVar);
                        if (this.M == null) {
                            ie2 ie2Var = new ie2(this, (byte) 2);
                            this.M = ie2Var;
                            nm.i3(ie2Var, 1500L);
                            return;
                        }
                        return;
                    } else if (i5 < i3) {
                        if (y21.a) {
                            tg4.b("ignore processParticipantsUpdate because of version");
                            return;
                        }
                        return;
                    }
                } else {
                    i2++;
                }
            }
        }
        long i6 = i();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            i = ((d1c) h50.g(1, arrayList)).date;
        } else {
            i = 0;
        }
        yv7.f(this.C.a).k(yv7.C2, Long.valueOf(elapsedRealtime));
        int size2 = mvcVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            d1c d1cVar = mvcVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = xa7.G1(d1cVar.peer);
            if (y21.a) {
                StringBuilder o = vs8.o(G1, "process participant ", " left = ");
                o.append(d1cVar.left);
                o.append(" versioned ");
                o.append(d1cVar.versioned);
                o.append(" flags = ");
                o.append(d1cVar.flags);
                o.append(" self = ");
                o.append(i6);
                o.append(" volume = ");
                h50.q(d1cVar.volume, o);
            }
            d1c d1cVar2 = (d1c) this.d.f(G1);
            boolean z9 = d1cVar.left;
            int i8 = size2;
            long j5 = i6;
            xo6 xo6Var = this.P;
            if (z9) {
                if (d1cVar2 == null && mvcVar.version == this.b.version) {
                    if (y21.a) {
                        tg4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (d1cVar2 != null) {
                    this.d.l(G1);
                    o(d1cVar2, false);
                    arrayList.remove(d1cVar2);
                    this.g.remove(d1cVar2);
                    if (xo6Var.g(G1, null) != null) {
                        int i9 = (G1 > j4 ? 1 : (G1 == j4 ? 0 : -1));
                        j5 j5Var = this.C;
                        if (i9 > 0) {
                            j = elapsedRealtime;
                            qzc b2 = gj7.w1(j5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = vs8.o(G1, "left remove from speaking ", " ");
                            if (b2 == null) {
                                str4 = null;
                            } else {
                                str4 = b2.first_name;
                            }
                            o2.append(str4);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = vs8.o(G1, "left remove from speaking ", " ");
                            if (O0 == null) {
                                str3 = null;
                            } else {
                                str3 = O0.title;
                            }
                            o3.append(str3);
                            Log.d("GroupCall", o3.toString());
                        }
                        xo6Var.l(G1);
                        z6 = z8;
                    } else {
                        j = elapsedRealtime;
                    }
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.f;
                        if (i10 >= arrayList2.size()) {
                            break;
                        }
                        if (xa7.G1(((oe2) arrayList2.get(i10)).a.peer) == xa7.G1(d1cVar2.peer)) {
                            arrayList2.remove(i10);
                            i10--;
                        }
                        i10++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                a1c a1cVar = this.b;
                int i11 = a1cVar.participants_count - 1;
                a1cVar.participants_count = i11;
                if (i11 < 0) {
                    a1cVar.participants_count = 0;
                }
            } else {
                j = elapsedRealtime;
                Long valueOf = Long.valueOf(G1);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    Long valueOf2 = Long.valueOf(G1);
                    hashSet.remove(valueOf2);
                    this.j.remove(valueOf2);
                }
                if (d1cVar2 != null) {
                    if (y21.a) {
                        tg4.b("new participant, update old");
                    }
                    d1cVar2.muted = d1cVar.muted;
                    if (d1cVar.muted && xo6Var.g(G1, null) != null) {
                        xo6Var.l(G1);
                        int i12 = (G1 > j4 ? 1 : (G1 == j4 ? 0 : -1));
                        j5 j5Var2 = this.C;
                        if (i12 > 0) {
                            qzc b22 = gj7.w1(j5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = vs8.o(G1, "muted remove from speaking ", " ");
                            if (b22 == null) {
                                str2 = null;
                            } else {
                                str2 = b22.first_name;
                            }
                            o4.append(str2);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            tub O02 = gj7.w1(j5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = vs8.o(G1, "muted remove from speaking ", " ");
                            if (O02 == null) {
                                str = null;
                            } else {
                                str = O02.title;
                            }
                            o5.append(str);
                            Log.d("GroupCall", o5.toString());
                        }
                        z6 = z8;
                    }
                    if (!d1cVar.min) {
                        d1cVar2.volume = d1cVar.volume;
                        d1cVar2.muted_by_you = d1cVar.muted_by_you;
                    } else {
                        int i13 = d1cVar.flags;
                        if ((i13 & 128) != 0 && (d1cVar2.flags & 128) == 0) {
                            d1cVar.flags = i13 & (-129);
                        }
                        if (d1cVar.volume_by_admin && d1cVar2.volume_by_admin) {
                            d1cVar2.volume = d1cVar.volume;
                        }
                    }
                    d1cVar2.flags = d1cVar.flags;
                    d1cVar2.can_self_unmute = d1cVar.can_self_unmute;
                    d1cVar2.video_joined = d1cVar.video_joined;
                    if (d1cVar2.raise_hand_rating == j4 && d1cVar.raise_hand_rating != j4) {
                        d1cVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    d1cVar2.raise_hand_rating = d1cVar.raise_hand_rating;
                    d1cVar2.date = d1cVar.date;
                    int max = Math.max(d1cVar2.active_date, d1cVar.active_date);
                    d1cVar2.lastTypingDate = max;
                    if (j != d1cVar2.lastVisibleDate) {
                        d1cVar2.active_date = max;
                    }
                    if (d1cVar2.source == d1cVar.source && j(d1cVar2.video, d1cVar.video) && j(d1cVar2.presentation, d1cVar.presentation)) {
                        e1c e1cVar2 = d1cVar2.video;
                        if (e1cVar2 != null && (e1cVar = d1cVar.video) != null) {
                            e1cVar2.paused = e1cVar.paused;
                        }
                    } else {
                        o(d1cVar2, false);
                        d1cVar2.video = d1cVar.video;
                        d1cVar2.presentation = d1cVar.presentation;
                        d1cVar2.source = d1cVar.source;
                        o(d1cVar2, z8);
                        d1cVar.presentationEndpoint = d1cVar2.presentationEndpoint;
                        d1cVar.videoEndpoint = d1cVar2.videoEndpoint;
                        d1cVar.videoIndex = d1cVar2.videoIndex;
                    }
                } else {
                    if (d1cVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        a1c a1cVar2 = this.b;
                        a1cVar2.participants_count++;
                        if (mvcVar.version == a1cVar2.version) {
                            if (y21.a) {
                                tg4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (y21.a) {
                            tg4.b("new participant, just joined");
                        }
                    }
                    if (d1cVar.raise_hand_rating != j4) {
                        d1cVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || d1cVar.date <= i || d1cVar.active_date != 0 || d1cVar.can_self_unmute || !d1cVar.muted || !d1cVar.min || this.t) {
                        arrayList.add(d1cVar);
                    }
                    this.d.k(G1, d1cVar);
                    o(d1cVar, true);
                }
                if (G1 == j5 && d1cVar.active_date == 0 && (d1cVar.can_self_unmute || !d1cVar.muted)) {
                    d1cVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
                }
                z5 = true;
            }
            if (G1 == j5) {
                z7 = true;
            }
            i7++;
            j2 = j4;
            size2 = i8;
            i6 = j5;
            elapsedRealtime = j;
            z2 = true;
            z4 = true;
        }
        int i14 = mvcVar.version;
        a1c a1cVar3 = this.b;
        if (i14 > a1cVar3.version) {
            a1cVar3.version = i14;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (y21.a) {
            h50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            e8e e8eVar = new e8e();
            e8eVar.call = h(this.a);
            e8eVar.offset = "";
            e8eVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(e8eVar, new je2(this, (byte) 0));
        }
        if (z4) {
            if (z5) {
                B();
            }
            yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            yv7.f(this.C.a).k(yv7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        yv7.f(this.C.a).k(yv7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            d1c d1cVar = (d1c) this.d.f(l.longValue());
            if (d1cVar != null) {
                if (i - d1cVar.lastTypingDate > 10) {
                    if (d1cVar.lastVisibleDate != i) {
                        d1cVar.active_date = i;
                    }
                    d1cVar.lastTypingDate = i;
                    z = true;
                }
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(l);
            }
        }
        if (arrayList2 != null) {
            m(arrayList2, true, null);
        }
        if (z) {
            B();
            yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        char c;
        ua uaVar = new ua((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, uaVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                mvc mvcVar = (mvc) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = mvcVar.version;
                if (i2 != i3 && i != i3) {
                    if (i < i3) {
                        c = 1;
                    } else {
                        c = 2;
                    }
                } else {
                    c = 0;
                }
                if (c == 0) {
                    q(mvcVar, true);
                    arrayList.remove(0);
                    z = true;
                } else if (c == 1) {
                    if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                        if (y21.a) {
                            tg4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                        }
                        if (z) {
                            this.I = System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    if (y21.a) {
                        tg4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
                    }
                    this.I = 0L;
                    arrayList.clear();
                    this.s = null;
                    l(true);
                    return;
                } else {
                    arrayList.remove(0);
                }
            }
            arrayList.clear();
            if (y21.a) {
                tg4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new je2(this, (byte) 3));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        yv7.f(this.C.a).k(yv7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(j5 j5Var, long j, ogd ogdVar) {
        boolean z;
        this.c = j;
        this.C = j5Var;
        a1c a1cVar = this.b;
        a1c a1cVar2 = ogdVar.call;
        goe.a(a1cVar, a1cVar2);
        this.b = a1cVar2;
        int i = a1cVar2.record_start_date;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        int size = ogdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            d1c d1cVar = ogdVar.participants.get(i2);
            this.d.k(xa7.G1(d1cVar.peer), d1cVar);
            this.e.add(d1cVar);
            o(d1cVar, true);
        }
        B();
        this.s = ogdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(j5 j5Var, a1c a1cVar) {
        boolean z;
        this.c = 0L;
        this.C = j5Var;
        goe.a(this.b, a1cVar);
        this.b = a1cVar;
        if (a1cVar.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        B();
        l(true);
        f();
        if (a1cVar.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void x() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getAccount() == this.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-this.c)) {
            sharedInstance.setParticipantsVolume();
        }
    }

    public final void y(p5c p5cVar) {
        if (p5cVar == null) {
            this.J = null;
        } else if (p5cVar instanceof y5c) {
            ?? tLObject = new TLObject();
            this.J = tLObject;
            tLObject.user_id = b6f.h(this.C.a).e();
        } else if (p5cVar instanceof z5c) {
            ?? tLObject2 = new TLObject();
            this.J = tLObject2;
            tLObject2.user_id = p5cVar.user_id;
        } else if (p5cVar instanceof v5c) {
            ?? tLObject3 = new TLObject();
            this.J = tLObject3;
            tLObject3.chat_id = p5cVar.chat_id;
        } else {
            ?? tLObject4 = new TLObject();
            this.J = tLObject4;
            tLObject4.channel_id = p5cVar.channel_id;
        }
    }

    public final void z(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new je2(this, (byte) 1));
    }
}
