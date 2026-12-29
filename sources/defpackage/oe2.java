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
public final class oe2 {
    public static int R;
    public pe2 A;
    public boolean B;
    public j5 C;
    public boolean E;
    public int F;
    public long I;
    public ukc J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public r3c b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public pe2 z;
    public sp6 d = new sp6();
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
    public final je2 D = new je2(this, (byte) 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final sp6 P = new sp6();
    public final o1 Q = new o1(this, (byte) 21);

    public static boolean E(u3c u3cVar, boolean z, oe2 oe2Var) {
        VoIPService sharedInstance;
        pe2 pe2Var;
        if (u3cVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (u3cVar.self) {
            if (sharedInstance.getVideoState(z) != 2) {
                return false;
            }
            return true;
        }
        pe2 pe2Var2 = oe2Var.A;
        if ((pe2Var2 != null && pe2Var2.a == u3cVar) || (((pe2Var = oe2Var.z) != null && pe2Var.a == u3cVar) || oe2Var.d.f(dc7.G1(u3cVar.peer)) != null)) {
            if (z) {
                if (u3cVar.presentation == null) {
                    return false;
                }
                return true;
            } else if (u3cVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(v3c v3cVar, v3c v3cVar2) {
        if (v3cVar == null) {
            if (v3cVar2 != null) {
                return false;
            }
            return true;
        }
        if (v3cVar2 != null && TextUtils.equals(v3cVar.endpoint, v3cVar2.endpoint) && v3cVar.source_groups.size() == v3cVar2.source_groups.size()) {
            int size = v3cVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                w3c w3cVar = v3cVar.source_groups.get(i);
                w3c w3cVar2 = v3cVar2.source_groups.get(i);
                if (TextUtils.equals(w3cVar.semantics, w3cVar2.semantics) && w3cVar.sources.size() == w3cVar2.sources.size()) {
                    int size2 = w3cVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (w3cVar2.sources.contains(w3cVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        r3c r3cVar = this.b;
        if (r3cVar.participants_count <= 0 && !r3cVar.rtmp_stream && !k()) {
            return false;
        }
        return true;
    }

    public final void B() {
        ArrayList<u3c> arrayList;
        ArrayList arrayList2;
        u3c u3cVar;
        int i;
        String str;
        int size;
        String str2;
        pe2 pe2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        bxb O0 = mk7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = qe2.w(14, O0);
        pe2 pe2Var2 = this.A;
        if (pe2Var2 != null) {
            arrayList3.add(pe2Var2);
        }
        final long i3 = i();
        VoIPService.getSharedInstance();
        u3c u3cVar2 = (u3c) this.d.f(i3);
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
            u3c u3cVar3 = arrayList.get(i5);
            boolean E = E(u3cVar3, false, this);
            boolean E2 = E(u3cVar3, true, this);
            if (!u3cVar3.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(gj3.n(u3cVar3.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (!E && !E2) {
                if (u3cVar3.self || !this.x || (u3cVar3.video == null && u3cVar3.presentation == null)) {
                    u3cVar3.videoIndex = 0;
                }
            } else {
                if (this.x) {
                    if (u3cVar3.videoIndex == 0) {
                        if (u3cVar3.self) {
                            u3cVar3.videoIndex = Integer.MAX_VALUE;
                        } else {
                            int i6 = R + 1;
                            R = i6;
                            u3cVar3.videoIndex = i6;
                        }
                    }
                } else {
                    u3cVar3.videoIndex = 0;
                }
                z2 = true;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r9, java.lang.Object r10) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.me2.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception unused) {
        }
        if (arrayList.isEmpty()) {
            u3cVar = null;
        } else {
            u3cVar = (u3c) h50.g(1, arrayList);
        }
        char c2 = 2;
        if ((E(u3cVar, false, this) || E(u3cVar, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!qe2.w(14, O0) || u3cVar.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                u3c u3cVar4 = arrayList.get(i7);
                char c3 = c2;
                if (u3cVar4.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(u3cVar4, false);
                    c = c3;
                    z = z2;
                    this.d.l(dc7.G1(u3cVar4.peer));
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
        if (!this.x && z3 && (pe2Var = this.z) != null) {
            arrayList3.add(pe2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            u3c u3cVar5 = arrayList.get(i10);
            if (this.x && u3cVar5.videoIndex != 0) {
                boolean z4 = u3cVar5.self;
                HashMap hashMap = this.i;
                if (!z4 && E(u3cVar5, true, this) && E(u3cVar5, false, this)) {
                    pe2 pe2Var3 = (pe2) hashMap.get(u3cVar5.videoEndpoint);
                    if (pe2Var3 == null) {
                        pe2Var3 = new pe2(u3cVar5, false);
                        hashMap.put(u3cVar5.videoEndpoint, pe2Var3);
                    } else {
                        pe2Var3.a = u3cVar5;
                        pe2Var3.b = false;
                    }
                    pe2 pe2Var4 = (pe2) hashMap.get(u3cVar5.presentationEndpoint);
                    if (pe2Var4 == null) {
                        pe2Var4 = new pe2(u3cVar5, true);
                    } else {
                        pe2Var4.a = u3cVar5;
                        pe2Var4.b = true;
                    }
                    arrayList3.add(pe2Var3);
                    if (pe2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(pe2Var4);
                    if (pe2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (u3cVar5.self) {
                    if (E(u3cVar5, true, this)) {
                        arrayList3.add(new pe2(u3cVar5, true));
                    }
                    if (E(u3cVar5, false, this)) {
                        arrayList3.add(new pe2(u3cVar5, false));
                    }
                } else {
                    boolean E3 = E(u3cVar5, true, this);
                    if (E3) {
                        str = u3cVar5.presentationEndpoint;
                    } else {
                        str = u3cVar5.videoEndpoint;
                    }
                    pe2 pe2Var5 = (pe2) hashMap.get(str);
                    if (pe2Var5 == null) {
                        pe2Var5 = new pe2(u3cVar5, E3);
                        if (E3) {
                            str2 = u3cVar5.presentationEndpoint;
                        } else {
                            str2 = u3cVar5.videoEndpoint;
                        }
                        hashMap.put(str2, pe2Var5);
                    } else {
                        pe2Var5.a = u3cVar5;
                        pe2Var5.b = E3;
                    }
                    arrayList3.add(pe2Var5);
                    if (pe2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            } else {
                arrayList4.add(u3cVar5);
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            u3c u3cVar6 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(gj3.n(u3cVar6.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                u3c u3cVar7 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(gj3.n(u3cVar7.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                u3c u3cVar8 = arrayList.get(i4);
                i4++;
                long n = gj3.n(u3cVar8.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (!og5.t5 && arrayList3.size() % 2 == 1) {
            arrayList3.add((pe2) arrayList3.remove(i9));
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
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new ke2(this, (byte) 2));
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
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
                ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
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
            bxb O0 = mk7.w1(this.C.a).O0(Long.valueOf(this.c));
            if (this.b.join_muted && !qe2.w(14, O0)) {
                z2 = false;
            } else {
                z2 = true;
            }
            tLObject.can_self_unmute = z2;
            tLObject.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (qe2.w(14, O0) || !qe2.T(O0) || O0.megagroup || tLObject.can_self_unmute) {
                tLObject.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            int i2 = (i > 0L ? 1 : (i == 0L ? 0 : -1));
            j5 j5Var = this.C;
            if (i2 > 0) {
                l2d c2 = mk7.w1(j5Var.a).c2(i);
                if (c2 != null) {
                    tLObject.about = c2.about;
                }
            } else {
                dxb P0 = mk7.w1(j5Var.a).P0(-i);
                if (P0 != null) {
                    tLObject.about = P0.about;
                }
            }
            this.d.k(i, tLObject);
            this.e.add(tLObject);
            B();
            if (z) {
                ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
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
        je2 je2Var = this.D;
        if (z) {
            nm.r(je2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            u3c u3cVar = (u3c) arrayList.get(i2);
            int i3 = currentTime - u3cVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(u3cVar.date, u3cVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            nm.i3(je2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (z21.a) {
                ug4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (!this.H.isEmpty()) {
            je2 je2Var = new je2(this, (byte) 3);
            this.M = je2Var;
            nm.i3(je2Var, 1000L);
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
        v3c v3cVar = new v3c();
        tLObject.video = v3cVar;
        v3cVar.paused = true;
        v3cVar.endpoint = "";
        this.z = new pe2(tLObject, false);
    }

    public final void g(List list) {
        u3c u3cVar;
        if (this.B && this.A != null) {
            return;
        }
        pe2 pe2Var = this.A;
        if (pe2Var != null) {
            u3cVar = pe2Var.a;
        } else {
            u3cVar = new TLObject();
        }
        ?? tLObject = new TLObject();
        u3cVar.peer = tLObject;
        tLObject.channel_id = this.c;
        u3cVar.video = new v3c();
        w3c w3cVar = new w3c();
        w3cVar.semantics = "SIM";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w3cVar.sources.add(Integer.valueOf(((z3c) it.next()).channel));
        }
        u3cVar.video.source_groups.add(w3cVar);
        u3cVar.video.endpoint = "unified";
        u3cVar.videoEndpoint = "unified";
        this.A = new pe2(u3cVar, false);
        B();
        nm.h3(new je2(this, (byte) 0));
    }

    public final y6c h(boolean z) {
        r3c r3cVar = this.b;
        if (r3cVar == null) {
            return null;
        }
        if (z) {
            if (r3cVar.invite_link == null) {
                return null;
            }
            ?? tLObject = new TLObject();
            tLObject.slug = (String) oq1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        r3c r3cVar2 = this.b;
        tLObject2.id = r3cVar2.id;
        tLObject2.access_hash = r3cVar2.access_hash;
        return tLObject2;
    }

    public final long i() {
        ukc ukcVar = this.J;
        if (ukcVar != null) {
            return dc7.G1(ukcVar);
        }
        return t9f.h(this.C.a).e();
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
            bbe bbeVar = new bbe();
            bbeVar.call = h(this.a);
            String str = this.s;
            if (str == null) {
                str = "";
            }
            bbeVar.offset = str;
            if (this.a) {
                i = mk7.w1(this.C.a).r4.O3.f();
            } else {
                i = 20;
            }
            bbeVar.limit = i;
            ConnectionsManager.getInstance(this.C.a).sendRequest(bbeVar, new mk1(this, z, bbeVar, (byte) 1));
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
        bbe bbeVar = new bbe();
        bbeVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                bbeVar.ids.add(mk7.w1(this.C.a).n1(longValue));
            } else {
                bbeVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        bbeVar.offset = "";
        bbeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(bbeVar, new vv0(this, i2, hu0Var, arrayList, hashSet2, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        u3c u3cVar;
        boolean z2;
        u3c u3cVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        u3c u3cVar3 = (u3c) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        sp6 sp6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            sp6 sp6Var2 = this.d;
            if (m != 0) {
                this.d = new sp6();
                sp6Var = sp6Var2;
            } else {
                sp6Var2.b();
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
            r3c r3cVar = this.b;
            r3cVar.version = i;
            r3cVar.participants_count = i2;
            if (z21.a) {
                h50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        ex7.f(this.C.a).k(ex7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 == size) {
                if (z && u3cVar3 != null && !z4) {
                    u3cVar = u3cVar3;
                    z4 = z4;
                } else {
                    z2 = z3;
                    i3++;
                    z3 = z2;
                    z4 = z4;
                }
            } else {
                u3cVar = (u3c) arrayList.get(i3);
                z4 = z4;
                if (u3cVar.self) {
                    z4 = true;
                }
            }
            u3c u3cVar4 = (u3c) this.d.f(dc7.G1(u3cVar.peer));
            if (u3cVar4 != null) {
                arrayList2.remove(u3cVar4);
                o(u3cVar4, z3);
                if (u3cVar4.self) {
                    max2 = u3cVar4.active_date;
                    u3cVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(u3cVar.active_date, u3cVar4.active_date);
                    u3cVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != u3cVar.lastVisibleDate) {
                    u3cVar.active_date = max2;
                }
            } else if (sp6Var != null && (u3cVar2 = (u3c) sp6Var.f(dc7.G1(u3cVar.peer))) != null) {
                if (u3cVar2.self) {
                    max = u3cVar2.active_date;
                    u3cVar.lastTypingDate = max;
                } else {
                    max = Math.max(u3cVar.active_date, u3cVar2.active_date);
                    u3cVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != u3cVar.lastVisibleDate) {
                    u3cVar.active_date = max;
                } else {
                    u3cVar.active_date = u3cVar2.active_date;
                }
                this.d.k(dc7.G1(u3cVar.peer), u3cVar);
                arrayList2.add(u3cVar);
                o(u3cVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(dc7.G1(u3cVar.peer), u3cVar);
            arrayList2.add(u3cVar);
            o(u3cVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        ex7 f = ex7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(ex7.x2, objArr);
        x();
    }

    public final void o(u3c u3cVar, boolean z) {
        v3c v3cVar;
        SparseArray sparseArray;
        int i;
        int i2 = u3cVar.source;
        SparseArray sparseArray2 = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray2.put(i2, u3cVar);
            } else {
                sparseArray2.remove(i2);
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                v3cVar = u3cVar.video;
            } else {
                v3cVar = u3cVar.presentation;
            }
            if (v3cVar != null) {
                if ((v3cVar.flags & 2) != 0 && (i = v3cVar.audio_source) != 0) {
                    if (z) {
                        sparseArray2.put(i, u3cVar);
                    } else {
                        sparseArray2.remove(i);
                    }
                }
                if (i3 == 0) {
                    sparseArray = this.q;
                } else {
                    sparseArray = this.r;
                }
                int size = v3cVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    w3c w3cVar = v3cVar.source_groups.get(i4);
                    int size2 = w3cVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = w3cVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray.put(intValue, u3cVar);
                        } else {
                            sparseArray.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = v3cVar.endpoint;
                    if (i3 == 0) {
                        u3cVar.videoEndpoint = str;
                    } else {
                        u3cVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    u3cVar.videoEndpoint = null;
                } else {
                    u3cVar.presentationEndpoint = null;
                }
            }
        }
    }

    public final void p(r3c r3cVar) {
        boolean z;
        if (this.b.version < r3cVar.version) {
            this.s = null;
            l(true);
        }
        hre.a(this.b, r3cVar);
        this.b = r3cVar;
        u3c u3cVar = (u3c) this.d.f(i());
        if (this.b.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(fyc fycVar, boolean z) {
        int i;
        long j;
        v3c v3cVar;
        String str;
        String str2;
        String str3;
        String str4;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = fycVar.participants.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                } else if (fycVar.participants.get(i2).versioned) {
                    int i3 = this.b.version;
                    int i4 = i3 + 1;
                    int i5 = fycVar.version;
                    if (i4 < i5) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (z21.a) {
                            h50.q(fycVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(fycVar);
                        if (this.M == null) {
                            je2 je2Var = new je2(this, (byte) 2);
                            this.M = je2Var;
                            nm.i3(je2Var, 1500L);
                            return;
                        }
                        return;
                    } else if (i5 < i3) {
                        if (z21.a) {
                            ug4.b("ignore processParticipantsUpdate because of version");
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
            i = ((u3c) h50.g(1, arrayList)).date;
        } else {
            i = 0;
        }
        ex7.f(this.C.a).k(ex7.C2, Long.valueOf(elapsedRealtime));
        int size2 = fycVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            u3c u3cVar = fycVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = dc7.G1(u3cVar.peer);
            if (z21.a) {
                StringBuilder o = nu8.o(G1, "process participant ", " left = ");
                o.append(u3cVar.left);
                o.append(" versioned ");
                o.append(u3cVar.versioned);
                o.append(" flags = ");
                o.append(u3cVar.flags);
                o.append(" self = ");
                o.append(i6);
                o.append(" volume = ");
                h50.q(u3cVar.volume, o);
            }
            u3c u3cVar2 = (u3c) this.d.f(G1);
            boolean z9 = u3cVar.left;
            int i8 = size2;
            long j5 = i6;
            sp6 sp6Var = this.P;
            if (z9) {
                if (u3cVar2 == null && fycVar.version == this.b.version) {
                    if (z21.a) {
                        ug4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (u3cVar2 != null) {
                    this.d.l(G1);
                    o(u3cVar2, false);
                    arrayList.remove(u3cVar2);
                    this.g.remove(u3cVar2);
                    if (sp6Var.g(G1, null) != null) {
                        int i9 = (G1 > j4 ? 1 : (G1 == j4 ? 0 : -1));
                        j5 j5Var = this.C;
                        if (i9 > 0) {
                            j = elapsedRealtime;
                            k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = nu8.o(G1, "left remove from speaking ", " ");
                            if (b2 == null) {
                                str4 = null;
                            } else {
                                str4 = b2.first_name;
                            }
                            o2.append(str4);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = nu8.o(G1, "left remove from speaking ", " ");
                            if (O0 == null) {
                                str3 = null;
                            } else {
                                str3 = O0.title;
                            }
                            o3.append(str3);
                            Log.d("GroupCall", o3.toString());
                        }
                        sp6Var.l(G1);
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
                        if (dc7.G1(((pe2) arrayList2.get(i10)).a.peer) == dc7.G1(u3cVar2.peer)) {
                            arrayList2.remove(i10);
                            i10--;
                        }
                        i10++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                r3c r3cVar = this.b;
                int i11 = r3cVar.participants_count - 1;
                r3cVar.participants_count = i11;
                if (i11 < 0) {
                    r3cVar.participants_count = 0;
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
                if (u3cVar2 != null) {
                    if (z21.a) {
                        ug4.b("new participant, update old");
                    }
                    u3cVar2.muted = u3cVar.muted;
                    if (u3cVar.muted && sp6Var.g(G1, null) != null) {
                        sp6Var.l(G1);
                        int i12 = (G1 > j4 ? 1 : (G1 == j4 ? 0 : -1));
                        j5 j5Var2 = this.C;
                        if (i12 > 0) {
                            k2d b22 = mk7.w1(j5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = nu8.o(G1, "muted remove from speaking ", " ");
                            if (b22 == null) {
                                str2 = null;
                            } else {
                                str2 = b22.first_name;
                            }
                            o4.append(str2);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            bxb O02 = mk7.w1(j5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = nu8.o(G1, "muted remove from speaking ", " ");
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
                    if (!u3cVar.min) {
                        u3cVar2.volume = u3cVar.volume;
                        u3cVar2.muted_by_you = u3cVar.muted_by_you;
                    } else {
                        int i13 = u3cVar.flags;
                        if ((i13 & 128) != 0 && (u3cVar2.flags & 128) == 0) {
                            u3cVar.flags = i13 & (-129);
                        }
                        if (u3cVar.volume_by_admin && u3cVar2.volume_by_admin) {
                            u3cVar2.volume = u3cVar.volume;
                        }
                    }
                    u3cVar2.flags = u3cVar.flags;
                    u3cVar2.can_self_unmute = u3cVar.can_self_unmute;
                    u3cVar2.video_joined = u3cVar.video_joined;
                    if (u3cVar2.raise_hand_rating == j4 && u3cVar.raise_hand_rating != j4) {
                        u3cVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    u3cVar2.raise_hand_rating = u3cVar.raise_hand_rating;
                    u3cVar2.date = u3cVar.date;
                    int max = Math.max(u3cVar2.active_date, u3cVar.active_date);
                    u3cVar2.lastTypingDate = max;
                    if (j != u3cVar2.lastVisibleDate) {
                        u3cVar2.active_date = max;
                    }
                    if (u3cVar2.source == u3cVar.source && j(u3cVar2.video, u3cVar.video) && j(u3cVar2.presentation, u3cVar.presentation)) {
                        v3c v3cVar2 = u3cVar2.video;
                        if (v3cVar2 != null && (v3cVar = u3cVar.video) != null) {
                            v3cVar2.paused = v3cVar.paused;
                        }
                    } else {
                        o(u3cVar2, false);
                        u3cVar2.video = u3cVar.video;
                        u3cVar2.presentation = u3cVar.presentation;
                        u3cVar2.source = u3cVar.source;
                        o(u3cVar2, z8);
                        u3cVar.presentationEndpoint = u3cVar2.presentationEndpoint;
                        u3cVar.videoEndpoint = u3cVar2.videoEndpoint;
                        u3cVar.videoIndex = u3cVar2.videoIndex;
                    }
                } else {
                    if (u3cVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        r3c r3cVar2 = this.b;
                        r3cVar2.participants_count++;
                        if (fycVar.version == r3cVar2.version) {
                            if (z21.a) {
                                ug4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (z21.a) {
                            ug4.b("new participant, just joined");
                        }
                    }
                    if (u3cVar.raise_hand_rating != j4) {
                        u3cVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || u3cVar.date <= i || u3cVar.active_date != 0 || u3cVar.can_self_unmute || !u3cVar.muted || !u3cVar.min || this.t) {
                        arrayList.add(u3cVar);
                    }
                    this.d.k(G1, u3cVar);
                    o(u3cVar, true);
                }
                if (G1 == j5 && u3cVar.active_date == 0 && (u3cVar.can_self_unmute || !u3cVar.muted)) {
                    u3cVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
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
        int i14 = fycVar.version;
        r3c r3cVar3 = this.b;
        if (i14 > r3cVar3.version) {
            r3cVar3.version = i14;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (z21.a) {
            h50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            bbe bbeVar = new bbe();
            bbeVar.call = h(this.a);
            bbeVar.offset = "";
            bbeVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(bbeVar, new ke2(this, (byte) 0));
        }
        if (z4) {
            if (z5) {
                B();
            }
            ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            ex7.f(this.C.a).k(ex7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        ex7.f(this.C.a).k(ex7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            u3c u3cVar = (u3c) this.d.f(l.longValue());
            if (u3cVar != null) {
                if (i - u3cVar.lastTypingDate > 10) {
                    if (u3cVar.lastVisibleDate != i) {
                        u3cVar.active_date = i;
                    }
                    u3cVar.lastTypingDate = i;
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
            ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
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
                fyc fycVar = (fyc) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = fycVar.version;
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
                    q(fycVar, true);
                    arrayList.remove(0);
                    z = true;
                } else if (c == 1) {
                    if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                        if (z21.a) {
                            ug4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                        }
                        if (z) {
                            this.I = System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    if (z21.a) {
                        ug4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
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
            if (z21.a) {
                ug4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new ke2(this, (byte) 3));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        ex7.f(this.C.a).k(ex7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(j5 j5Var, long j, ijd ijdVar) {
        boolean z;
        this.c = j;
        this.C = j5Var;
        r3c r3cVar = this.b;
        r3c r3cVar2 = ijdVar.call;
        hre.a(r3cVar, r3cVar2);
        this.b = r3cVar2;
        int i = r3cVar2.record_start_date;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        int size = ijdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            u3c u3cVar = ijdVar.participants.get(i2);
            this.d.k(dc7.G1(u3cVar.peer), u3cVar);
            this.e.add(u3cVar);
            o(u3cVar, true);
        }
        B();
        this.s = ijdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(j5 j5Var, r3c r3cVar) {
        boolean z;
        this.c = 0L;
        this.C = j5Var;
        hre.a(this.b, r3cVar);
        this.b = r3cVar;
        if (r3cVar.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        B();
        l(true);
        f();
        if (r3cVar.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void x() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getAccount() == this.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-this.c)) {
            sharedInstance.setParticipantsVolume();
        }
    }

    public final void y(g8c g8cVar) {
        if (g8cVar == null) {
            this.J = null;
        } else if (g8cVar instanceof p8c) {
            ?? tLObject = new TLObject();
            this.J = tLObject;
            tLObject.user_id = t9f.h(this.C.a).e();
        } else if (g8cVar instanceof q8c) {
            ?? tLObject2 = new TLObject();
            this.J = tLObject2;
            tLObject2.user_id = g8cVar.user_id;
        } else if (g8cVar instanceof m8c) {
            ?? tLObject3 = new TLObject();
            this.J = tLObject3;
            tLObject3.chat_id = g8cVar.chat_id;
        } else {
            ?? tLObject4 = new TLObject();
            this.J = tLObject4;
            tLObject4.channel_id = g8cVar.channel_id;
        }
    }

    public final void z(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new ke2(this, (byte) 1));
    }
}
