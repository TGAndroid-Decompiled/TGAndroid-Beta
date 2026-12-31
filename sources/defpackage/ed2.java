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
public final class ed2 {
    public static int R;
    public fd2 A;
    public boolean B;
    public l5 C;
    public boolean E;
    public int F;
    public long I;
    public bnc J;
    public Runnable M;
    public long N;
    public boolean O;
    public boolean a;
    public tyb b;
    public long c;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public fd2 z;
    public bm6 d = new bm6();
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
    public final zc2 D = new zc2(this, (byte) 1);
    public final HashSet G = new HashSet();
    public final ArrayList H = new ArrayList();
    public final HashSet K = new HashSet();
    public final HashSet L = new HashSet();
    public final bm6 P = new bm6();
    public final o1 Q = new o1(this, (byte) 21);

    public static boolean E(xyb xybVar, boolean z, ed2 ed2Var) {
        VoIPService sharedInstance;
        fd2 fd2Var;
        if (xybVar == null || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return false;
        }
        if (xybVar.self) {
            if (sharedInstance.getVideoState(z) != 2) {
                return false;
            }
            return true;
        }
        fd2 fd2Var2 = ed2Var.A;
        if ((fd2Var2 != null && fd2Var2.a == xybVar) || (((fd2Var = ed2Var.z) != null && fd2Var.a == xybVar) || ed2Var.d.f(z77.G1(xybVar.peer)) != null)) {
            if (z) {
                if (xybVar.presentation == null) {
                    return false;
                }
                return true;
            } else if (xybVar.video != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(yyb yybVar, yyb yybVar2) {
        if (yybVar == null) {
            if (yybVar2 != null) {
                return false;
            }
            return true;
        }
        if (yybVar2 != null && TextUtils.equals(yybVar.endpoint, yybVar2.endpoint) && yybVar.source_groups.size() == yybVar2.source_groups.size()) {
            int size = yybVar.source_groups.size();
            for (int i = 0; i < size; i++) {
                zyb zybVar = yybVar.source_groups.get(i);
                zyb zybVar2 = yybVar2.source_groups.get(i);
                if (TextUtils.equals(zybVar.semantics, zybVar2.semantics) && zybVar.sources.size() == zybVar2.sources.size()) {
                    int size2 = zybVar.sources.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (zybVar2.sources.contains(zybVar.sources.get(i2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean A() {
        tyb tybVar = this.b;
        if (tybVar.participants_count <= 0 && !tybVar.rtmp_stream && !k()) {
            return false;
        }
        return true;
    }

    public final void B() {
        ArrayList<xyb> arrayList;
        ArrayList arrayList2;
        xyb xybVar;
        int i;
        String str;
        int size;
        String str2;
        fd2 fd2Var;
        char c;
        boolean z;
        int i2;
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        ArrayList arrayList4 = this.g;
        arrayList4.clear();
        iqb O0 = gg7.w1(this.C.a).O0(Long.valueOf(this.c));
        final boolean w = gd2.w(14, O0);
        fd2 fd2Var2 = this.A;
        if (fd2Var2 != null) {
            arrayList3.add(fd2Var2);
        }
        final long i3 = i();
        VoIPService.getSharedInstance();
        xyb xybVar2 = (xyb) this.d.f(i3);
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
            xyb xybVar3 = arrayList.get(i5);
            boolean E = E(xybVar3, false, this);
            boolean E2 = E(xybVar3, true, this);
            if (!xybVar3.self && (E || E2)) {
                this.y++;
            }
            if (arrayList2.contains(Long.valueOf(nth.n(xybVar3.peer)))) {
                arrayList.remove(i5);
                i5--;
            }
            if (!E && !E2) {
                if (xybVar3.self || !this.x || (xybVar3.video == null && xybVar3.presentation == null)) {
                    xybVar3.videoIndex = 0;
                }
            } else {
                if (this.x) {
                    if (xybVar3.videoIndex == 0) {
                        if (xybVar3.self) {
                            xybVar3.videoIndex = Integer.MAX_VALUE;
                        } else {
                            int i6 = R + 1;
                            R = i6;
                            xybVar3.videoIndex = i6;
                        }
                    }
                } else {
                    xybVar3.videoIndex = 0;
                }
                z2 = true;
            }
            i5++;
        }
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r9, java.lang.Object r10) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception unused) {
        }
        if (arrayList.isEmpty()) {
            xybVar = null;
        } else {
            xybVar = (xyb) c50.g(1, arrayList);
        }
        char c2 = 2;
        if ((E(xybVar, false, this) || E(xybVar, true, this)) && (i = this.b.unmuted_video_count) > this.y) {
            this.y = i;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && sharedInstance.groupCall == this && (sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(true) == 2)) {
                this.y--;
            }
        }
        int i7 = 5000;
        if (arrayList.size() > 5000 && (!gd2.w(14, O0) || xybVar.raise_hand_rating == 0)) {
            int size3 = arrayList.size();
            int i8 = 5000;
            while (i8 < size3) {
                xyb xybVar4 = arrayList.get(i7);
                char c3 = c2;
                if (xybVar4.raise_hand_rating != 0) {
                    c = c3;
                    z = z2;
                    i2 = 5000;
                } else {
                    o(xybVar4, false);
                    c = c3;
                    z = z2;
                    this.d.l(z77.G1(xybVar4.peer));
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
        if (!this.x && z3 && (fd2Var = this.z) != null) {
            arrayList3.add(fd2Var);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            xyb xybVar5 = arrayList.get(i10);
            if (this.x && xybVar5.videoIndex != 0) {
                boolean z4 = xybVar5.self;
                HashMap hashMap = this.i;
                if (!z4 && E(xybVar5, true, this) && E(xybVar5, false, this)) {
                    fd2 fd2Var3 = (fd2) hashMap.get(xybVar5.videoEndpoint);
                    if (fd2Var3 == null) {
                        fd2Var3 = new fd2(xybVar5, false);
                        hashMap.put(xybVar5.videoEndpoint, fd2Var3);
                    } else {
                        fd2Var3.a = xybVar5;
                        fd2Var3.b = false;
                    }
                    fd2 fd2Var4 = (fd2) hashMap.get(xybVar5.presentationEndpoint);
                    if (fd2Var4 == null) {
                        fd2Var4 = new fd2(xybVar5, true);
                    } else {
                        fd2Var4.a = xybVar5;
                        fd2Var4.b = true;
                    }
                    arrayList3.add(fd2Var3);
                    if (fd2Var3.c > 1.0f) {
                        i9 = arrayList3.size() - 1;
                    }
                    arrayList3.add(fd2Var4);
                    if (fd2Var4.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                } else if (xybVar5.self) {
                    if (E(xybVar5, true, this)) {
                        arrayList3.add(new fd2(xybVar5, true));
                    }
                    if (E(xybVar5, false, this)) {
                        arrayList3.add(new fd2(xybVar5, false));
                    }
                } else {
                    boolean E3 = E(xybVar5, true, this);
                    if (E3) {
                        str = xybVar5.presentationEndpoint;
                    } else {
                        str = xybVar5.videoEndpoint;
                    }
                    fd2 fd2Var5 = (fd2) hashMap.get(str);
                    if (fd2Var5 == null) {
                        fd2Var5 = new fd2(xybVar5, E3);
                        if (E3) {
                            str2 = xybVar5.presentationEndpoint;
                        } else {
                            str2 = xybVar5.videoEndpoint;
                        }
                        hashMap.put(str2, fd2Var5);
                    } else {
                        fd2Var5.a = xybVar5;
                        fd2Var5.b = E3;
                    }
                    arrayList3.add(fd2Var5);
                    if (fd2Var5.c > 1.0f) {
                        size = arrayList3.size();
                        i9 = size - 1;
                    }
                }
            } else {
                arrayList4.add(xybVar5);
            }
        }
        int size4 = arrayList.size();
        int i11 = 0;
        while (i11 < size4) {
            xyb xybVar6 = arrayList.get(i11);
            i11++;
            arrayList2.remove(Long.valueOf(nth.n(xybVar6.peer)));
        }
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (this.b != null && sharedInstance2 != null && sharedInstance2.isConference() && sharedInstance2.groupCall == this) {
            int size5 = arrayList.size();
            int i12 = 0;
            while (i12 < size5) {
                xyb xybVar7 = arrayList.get(i12);
                i12++;
                sharedInstance2.conference.joiningBlockchainParticipants.remove(Long.valueOf(nth.n(xybVar7.peer)));
            }
            ArrayList arrayList5 = this.l;
            arrayList5.clear();
            arrayList5.addAll(sharedInstance2.conference.getShadyLeftParticipants(arrayList));
            ArrayList arrayList6 = this.m;
            arrayList6.clear();
            arrayList6.addAll(sharedInstance2.conference.getShadyJoiningParticipants(arrayList));
            int size6 = arrayList.size();
            while (i4 < size6) {
                xyb xybVar8 = arrayList.get(i4);
                i4++;
                long n = nth.n(xybVar8.peer);
                Long valueOf = Long.valueOf(n);
                HashSet hashSet = this.n;
                if (hashSet.contains(valueOf)) {
                    hashSet.remove(Long.valueOf(n));
                    this.j.remove(Long.valueOf(n));
                }
            }
        }
        if (!rd5.t5 && arrayList3.size() % 2 == 1) {
            arrayList3.add((fd2) arrayList3.remove(i9));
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
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new ad2(this, (byte) 1));
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void D() {
        B();
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE, 0L);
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
                ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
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
            iqb O0 = gg7.w1(this.C.a).O0(Long.valueOf(this.c));
            if (this.b.join_muted && !gd2.w(14, O0)) {
                z2 = false;
            } else {
                z2 = true;
            }
            tLObject.can_self_unmute = z2;
            tLObject.date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            if (gd2.w(14, O0) || !gd2.T(O0) || O0.megagroup || tLObject.can_self_unmute) {
                tLObject.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
            }
            int i2 = (i > 0L ? 1 : (i == 0L ? 0 : -1));
            l5 l5Var = this.C;
            if (i2 > 0) {
                t8d c2 = gg7.w1(l5Var.a).c2(i);
                if (c2 != null) {
                    tLObject.about = c2.about;
                }
            } else {
                lqb P0 = gg7.w1(l5Var.a).P0(-i);
                if (P0 != null) {
                    tLObject.about = P0.about;
                }
            }
            this.d.k(i, tLObject);
            this.e.add(tLObject);
            B();
            if (z) {
                ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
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
        zc2 zc2Var = this.D;
        if (z) {
            pm.r(zc2Var);
            this.E = false;
        }
        int currentTime = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            xyb xybVar = (xyb) arrayList.get(i2);
            int i3 = currentTime - xybVar.active_date;
            if (i3 < 5) {
                i = Math.min(i3, i);
            }
            if (Math.max(xybVar.date, xybVar.active_date) <= currentTime - 5) {
                break;
            }
        }
        if (i != Integer.MAX_VALUE) {
            pm.i3(zc2Var, i * 1000);
            this.E = true;
        }
    }

    public final void e() {
        this.M = null;
        if (this.I != 0 && System.currentTimeMillis() - this.I >= 1500) {
            if (n21.a) {
                qe4.b("QUEUE GROUP CALL UPDATES WAIT TIMEOUT - CHECK QUEUE");
            }
            s();
        }
        if (!this.H.isEmpty()) {
            zc2 zc2Var = new zc2(this, (byte) 3);
            this.M = zc2Var;
            pm.i3(zc2Var, 1000L);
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
        yyb yybVar = new yyb();
        tLObject.video = yybVar;
        yybVar.paused = true;
        yybVar.endpoint = "";
        this.z = new fd2(tLObject, false);
    }

    public final void g(List list) {
        xyb xybVar;
        if (this.B && this.A != null) {
            return;
        }
        fd2 fd2Var = this.A;
        if (fd2Var != null) {
            xybVar = fd2Var.a;
        } else {
            xybVar = new TLObject();
        }
        ?? tLObject = new TLObject();
        xybVar.peer = tLObject;
        tLObject.channel_id = this.c;
        xybVar.video = new yyb();
        zyb zybVar = new zyb();
        zybVar.semantics = "SIM";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zybVar.sources.add(Integer.valueOf(((czb) it.next()).channel));
        }
        xybVar.video.source_groups.add(zybVar);
        xybVar.video.endpoint = "unified";
        xybVar.videoEndpoint = "unified";
        this.A = new fd2(xybVar, false);
        B();
        pm.h3(new zc2(this, (byte) 0));
    }

    public final c2c h(boolean z) {
        tyb tybVar = this.b;
        if (tybVar == null) {
            return null;
        }
        if (z) {
            if (tybVar.invite_link == null) {
                return null;
            }
            ?? tLObject = new TLObject();
            tLObject.slug = (String) vp1.n(1, Uri.parse(this.b.invite_link).getPathSegments());
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tyb tybVar2 = this.b;
        tLObject2.id = tybVar2.id;
        tLObject2.access_hash = tybVar2.access_hash;
        return tLObject2;
    }

    public final long i() {
        bnc bncVar = this.J;
        if (bncVar != null) {
            return z77.G1(bncVar);
        }
        return zhf.h(this.C.a).e();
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
            cke ckeVar = new cke();
            ckeVar.call = h(this.a);
            String str = this.s;
            if (str == null) {
                str = "";
            }
            ckeVar.offset = str;
            if (this.a) {
                i = gg7.w1(this.C.a).r4.O3.f();
            } else {
                i = 20;
            }
            ckeVar.limit = i;
            ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new vj1(this, z, ckeVar, (byte) 1));
        }
    }

    public final void m(ArrayList arrayList, boolean z, wt0 wt0Var) {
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
        cke ckeVar = new cke();
        ckeVar.call = h(this.a);
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            long longValue = ((Long) arrayList.get(i3)).longValue();
            if (z) {
                ckeVar.ids.add(gg7.w1(this.C.a).n1(longValue));
            } else {
                ckeVar.sources.add(Integer.valueOf((int) longValue));
            }
        }
        ckeVar.offset = "";
        ckeVar.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new kv0(this, i2, wt0Var, arrayList, hashSet2, (byte) 2));
    }

    public final void n(ArrayList arrayList, boolean z, String str, String str2, int i, int i2) {
        xyb xybVar;
        boolean z2;
        xyb xybVar2;
        int max;
        int max2;
        System.currentTimeMillis();
        xyb xybVar3 = (xyb) this.d.f(i());
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList2 = this.e;
        bm6 bm6Var = null;
        if (isEmpty) {
            int m = this.d.m();
            bm6 bm6Var2 = this.d;
            if (m != 0) {
                this.d = new bm6();
                bm6Var = bm6Var2;
            } else {
                bm6Var2.b();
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
            tyb tybVar = this.b;
            tybVar.version = i;
            tybVar.participants_count = i2;
            if (n21.a) {
                c50.q(this.b.participants_count, new StringBuilder("new participants count "));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        ws7.f(this.C.a).k(ws7.C2, Long.valueOf(elapsedRealtime));
        int size = arrayList.size();
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= size) {
            if (i3 == size) {
                if (z && xybVar3 != null && !z4) {
                    xybVar = xybVar3;
                    z4 = z4;
                } else {
                    z2 = z3;
                    i3++;
                    z3 = z2;
                    z4 = z4;
                }
            } else {
                xybVar = (xyb) arrayList.get(i3);
                z4 = z4;
                if (xybVar.self) {
                    z4 = true;
                }
            }
            xyb xybVar4 = (xyb) this.d.f(z77.G1(xybVar.peer));
            if (xybVar4 != null) {
                arrayList2.remove(xybVar4);
                o(xybVar4, z3);
                if (xybVar4.self) {
                    max2 = xybVar4.active_date;
                    xybVar.lastTypingDate = max2;
                } else {
                    max2 = Math.max(xybVar.active_date, xybVar4.active_date);
                    xybVar.lastTypingDate = max2;
                }
                if (elapsedRealtime != xybVar.lastVisibleDate) {
                    xybVar.active_date = max2;
                }
            } else if (bm6Var != null && (xybVar2 = (xyb) bm6Var.f(z77.G1(xybVar.peer))) != null) {
                if (xybVar2.self) {
                    max = xybVar2.active_date;
                    xybVar.lastTypingDate = max;
                } else {
                    max = Math.max(xybVar.active_date, xybVar2.active_date);
                    xybVar.lastTypingDate = max;
                }
                z2 = z3;
                if (elapsedRealtime != xybVar.lastVisibleDate) {
                    xybVar.active_date = max;
                } else {
                    xybVar.active_date = xybVar2.active_date;
                }
                this.d.k(z77.G1(xybVar.peer), xybVar);
                arrayList2.add(xybVar);
                o(xybVar, true);
                i3++;
                z3 = z2;
                z4 = z4;
            }
            z2 = z3;
            this.d.k(z77.G1(xybVar.peer), xybVar);
            arrayList2.add(xybVar);
            o(xybVar, true);
            i3++;
            z3 = z2;
            z4 = z4;
        }
        boolean z5 = z3;
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        B();
        ws7 f = ws7.f(this.C.a);
        Long valueOf = Long.valueOf(this.c);
        Long valueOf2 = Long.valueOf(this.b.id);
        Object[] objArr = new Object[3];
        objArr[z5 ? 1 : 0] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = Boolean.FALSE;
        f.k(ws7.x2, objArr);
        x();
    }

    public final void o(xyb xybVar, boolean z) {
        yyb yybVar;
        SparseArray sparseArray;
        int i;
        int i2 = xybVar.source;
        SparseArray sparseArray2 = this.p;
        if (i2 != 0) {
            if (z) {
                sparseArray2.put(i2, xybVar);
            } else {
                sparseArray2.remove(i2);
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                yybVar = xybVar.video;
            } else {
                yybVar = xybVar.presentation;
            }
            if (yybVar != null) {
                if ((yybVar.flags & 2) != 0 && (i = yybVar.audio_source) != 0) {
                    if (z) {
                        sparseArray2.put(i, xybVar);
                    } else {
                        sparseArray2.remove(i);
                    }
                }
                if (i3 == 0) {
                    sparseArray = this.q;
                } else {
                    sparseArray = this.r;
                }
                int size = yybVar.source_groups.size();
                for (int i4 = 0; i4 < size; i4++) {
                    zyb zybVar = yybVar.source_groups.get(i4);
                    int size2 = zybVar.sources.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int intValue = zybVar.sources.get(i5).intValue();
                        if (z) {
                            sparseArray.put(intValue, xybVar);
                        } else {
                            sparseArray.remove(intValue);
                        }
                    }
                }
                if (z) {
                    String str = yybVar.endpoint;
                    if (i3 == 0) {
                        xybVar.videoEndpoint = str;
                    } else {
                        xybVar.presentationEndpoint = str;
                    }
                } else if (i3 == 0) {
                    xybVar.videoEndpoint = null;
                } else {
                    xybVar.presentationEndpoint = null;
                }
            }
        }
    }

    public final void p(tyb tybVar) {
        boolean z;
        if (this.b.version < tybVar.version) {
            this.s = null;
            l(true);
        }
        d0f.a(this.b, tybVar);
        this.b = tybVar;
        xyb xybVar = (xyb) this.d.f(i());
        if (this.b.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void q(n4d n4dVar, boolean z) {
        int i;
        long j;
        yyb yybVar;
        String str;
        String str2;
        String str3;
        String str4;
        long j2 = 0;
        boolean z2 = true;
        if (!z) {
            int size = n4dVar.participants.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                } else if (n4dVar.participants.get(i2).versioned) {
                    int i3 = this.b.version;
                    int i4 = i3 + 1;
                    int i5 = n4dVar.version;
                    if (i4 < i5) {
                        if (!this.v && this.I != 0 && Math.abs(System.currentTimeMillis() - this.I) > 1500) {
                            this.s = null;
                            l(true);
                            return;
                        }
                        if (this.I == 0) {
                            this.I = System.currentTimeMillis();
                        }
                        if (n21.a) {
                            c50.q(n4dVar.version, new StringBuilder("add TL_updateGroupCallParticipants to queue "));
                        }
                        this.H.add(n4dVar);
                        if (this.M == null) {
                            zc2 zc2Var = new zc2(this, (byte) 2);
                            this.M = zc2Var;
                            pm.i3(zc2Var, 1500L);
                            return;
                        }
                        return;
                    } else if (i5 < i3) {
                        if (n21.a) {
                            qe4.b("ignore processParticipantsUpdate because of version");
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
            i = ((xyb) c50.g(1, arrayList)).date;
        } else {
            i = 0;
        }
        ws7.f(this.C.a).k(ws7.C2, Long.valueOf(elapsedRealtime));
        int size2 = n4dVar.participants.size();
        long j3 = 0;
        int i7 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (i7 < size2) {
            long j4 = j2;
            xyb xybVar = n4dVar.participants.get(i7);
            boolean z8 = z2;
            long G1 = z77.G1(xybVar.peer);
            if (n21.a) {
                StringBuilder o = qp8.o(G1, "process participant ", " left = ");
                o.append(xybVar.left);
                o.append(" versioned ");
                o.append(xybVar.versioned);
                o.append(" flags = ");
                o.append(xybVar.flags);
                o.append(" self = ");
                o.append(i6);
                o.append(" volume = ");
                c50.q(xybVar.volume, o);
            }
            xyb xybVar2 = (xyb) this.d.f(G1);
            boolean z9 = xybVar.left;
            int i8 = size2;
            long j5 = i6;
            bm6 bm6Var = this.P;
            if (z9) {
                if (xybVar2 == null && n4dVar.version == this.b.version) {
                    if (n21.a) {
                        qe4.b("unknowd participant left, reload call");
                    }
                    z3 = z8;
                }
                if (xybVar2 != null) {
                    this.d.l(G1);
                    o(xybVar2, false);
                    arrayList.remove(xybVar2);
                    this.g.remove(xybVar2);
                    if (bm6Var.g(G1, null) != null) {
                        int i9 = (G1 > j4 ? 1 : (G1 == j4 ? 0 : -1));
                        l5 l5Var = this.C;
                        if (i9 > 0) {
                            j = elapsedRealtime;
                            s8d b2 = gg7.w1(l5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o2 = qp8.o(G1, "left remove from speaking ", " ");
                            if (b2 == null) {
                                str4 = null;
                            } else {
                                str4 = b2.first_name;
                            }
                            o2.append(str4);
                            Log.d("GroupCall", o2.toString());
                        } else {
                            j = elapsedRealtime;
                            iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o3 = qp8.o(G1, "left remove from speaking ", " ");
                            if (O0 == null) {
                                str3 = null;
                            } else {
                                str3 = O0.title;
                            }
                            o3.append(str3);
                            Log.d("GroupCall", o3.toString());
                        }
                        bm6Var.l(G1);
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
                        if (z77.G1(((fd2) arrayList2.get(i10)).a.peer) == z77.G1(xybVar2.peer)) {
                            arrayList2.remove(i10);
                            i10--;
                        }
                        i10++;
                    }
                } else {
                    j = elapsedRealtime;
                }
                tyb tybVar = this.b;
                int i11 = tybVar.participants_count - 1;
                tybVar.participants_count = i11;
                if (i11 < 0) {
                    tybVar.participants_count = 0;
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
                if (xybVar2 != null) {
                    if (n21.a) {
                        qe4.b("new participant, update old");
                    }
                    xybVar2.muted = xybVar.muted;
                    if (xybVar.muted && bm6Var.g(G1, null) != null) {
                        bm6Var.l(G1);
                        int i12 = (G1 > j4 ? 1 : (G1 == j4 ? 0 : -1));
                        l5 l5Var2 = this.C;
                        if (i12 > 0) {
                            s8d b22 = gg7.w1(l5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o4 = qp8.o(G1, "muted remove from speaking ", " ");
                            if (b22 == null) {
                                str2 = null;
                            } else {
                                str2 = b22.first_name;
                            }
                            o4.append(str2);
                            Log.d("GroupCall", o4.toString());
                        } else {
                            iqb O02 = gg7.w1(l5Var2.a).O0(Long.valueOf(-G1));
                            StringBuilder o5 = qp8.o(G1, "muted remove from speaking ", " ");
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
                    if (!xybVar.min) {
                        xybVar2.volume = xybVar.volume;
                        xybVar2.muted_by_you = xybVar.muted_by_you;
                    } else {
                        int i13 = xybVar.flags;
                        if ((i13 & 128) != 0 && (xybVar2.flags & 128) == 0) {
                            xybVar.flags = i13 & (-129);
                        }
                        if (xybVar.volume_by_admin && xybVar2.volume_by_admin) {
                            xybVar2.volume = xybVar.volume;
                        }
                    }
                    xybVar2.flags = xybVar.flags;
                    xybVar2.can_self_unmute = xybVar.can_self_unmute;
                    xybVar2.video_joined = xybVar.video_joined;
                    if (xybVar2.raise_hand_rating == j4 && xybVar.raise_hand_rating != j4) {
                        xybVar2.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    xybVar2.raise_hand_rating = xybVar.raise_hand_rating;
                    xybVar2.date = xybVar.date;
                    int max = Math.max(xybVar2.active_date, xybVar.active_date);
                    xybVar2.lastTypingDate = max;
                    if (j != xybVar2.lastVisibleDate) {
                        xybVar2.active_date = max;
                    }
                    if (xybVar2.source == xybVar.source && j(xybVar2.video, xybVar.video) && j(xybVar2.presentation, xybVar.presentation)) {
                        yyb yybVar2 = xybVar2.video;
                        if (yybVar2 != null && (yybVar = xybVar.video) != null) {
                            yybVar2.paused = yybVar.paused;
                        }
                    } else {
                        o(xybVar2, false);
                        xybVar2.video = xybVar.video;
                        xybVar2.presentation = xybVar.presentation;
                        xybVar2.source = xybVar.source;
                        o(xybVar2, z8);
                        xybVar.presentationEndpoint = xybVar2.presentationEndpoint;
                        xybVar.videoEndpoint = xybVar2.videoEndpoint;
                        xybVar.videoIndex = xybVar2.videoIndex;
                    }
                } else {
                    if (xybVar.just_joined) {
                        if (G1 != j5) {
                            j3 = G1;
                        }
                        tyb tybVar2 = this.b;
                        tybVar2.participants_count++;
                        if (n4dVar.version == tybVar2.version) {
                            if (n21.a) {
                                qe4.b("new participant, just joined, reload call");
                            }
                            z3 = true;
                        } else if (n21.a) {
                            qe4.b("new participant, just joined");
                        }
                    }
                    if (xybVar.raise_hand_rating != j4) {
                        xybVar.lastRaiseHandDate = SystemClock.elapsedRealtime();
                    }
                    if (G1 == j5 || arrayList.size() < 20 || xybVar.date <= i || xybVar.active_date != 0 || xybVar.can_self_unmute || !xybVar.muted || !xybVar.min || this.t) {
                        arrayList.add(xybVar);
                    }
                    this.d.k(G1, xybVar);
                    o(xybVar, true);
                }
                if (G1 == j5 && xybVar.active_date == 0 && (xybVar.can_self_unmute || !xybVar.muted)) {
                    xybVar.active_date = ConnectionsManager.getInstance(this.C.a).getCurrentTime();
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
        int i14 = n4dVar.version;
        tyb tybVar3 = this.b;
        if (i14 > tybVar3.version) {
            tybVar3.version = i14;
            if (!z) {
                s();
            }
        }
        if (this.b.participants_count < this.d.m()) {
            this.b.participants_count = this.d.m();
        }
        if (n21.a) {
            c50.q(this.b.participants_count, new StringBuilder("new participants count after update "));
        }
        if (z3 && !this.O && SystemClock.elapsedRealtime() - this.N >= 30000) {
            this.O = true;
            cke ckeVar = new cke();
            ckeVar.call = h(this.a);
            ckeVar.offset = "";
            ckeVar.limit = 1;
            ConnectionsManager.getInstance(this.C.a).sendRequest(ckeVar, new ad2(this, (byte) 3));
        }
        if (z4) {
            if (z5) {
                B();
            }
            ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.valueOf(z7), Long.valueOf(j3));
        }
        if (z6) {
            ws7.f(this.C.a).k(ws7.z2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void r(int i, ArrayList arrayList) {
        ws7.f(this.C.a).k(ws7.C2, Long.valueOf(SystemClock.elapsedRealtime()));
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Long l = (Long) arrayList.get(i2);
            xyb xybVar = (xyb) this.d.f(l.longValue());
            if (xybVar != null) {
                if (i - xybVar.lastTypingDate > 10) {
                    if (xybVar.lastVisibleDate != i) {
                        xybVar.active_date = i;
                    }
                    xybVar.lastTypingDate = i;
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
            ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
        }
    }

    public final void s() {
        char c;
        wa waVar = new wa((byte) 25);
        ArrayList arrayList = this.H;
        Collections.sort(arrayList, waVar);
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean z = false;
            while (arrayList.size() > 0) {
                n4d n4dVar = (n4d) arrayList.get(0);
                int i = this.b.version;
                int i2 = i + 1;
                int i3 = n4dVar.version;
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
                    q(n4dVar, true);
                    arrayList.remove(0);
                    z = true;
                } else if (c == 1) {
                    if (this.I != 0 && (z || Math.abs(System.currentTimeMillis() - this.I) <= 1500)) {
                        if (n21.a) {
                            qe4.b("HOLE IN GROUP CALL UPDATES QUEUE - will wait more time");
                        }
                        if (z) {
                            this.I = System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    if (n21.a) {
                        qe4.b("HOLE IN GROUP CALL UPDATES QUEUE - reload participants");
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
            if (n21.a) {
                qe4.b("GROUP CALL UPDATES QUEUE PROCEED - OK");
            }
        }
        this.I = 0L;
    }

    public final void t() {
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.limit = 100;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new ad2(this, (byte) 2));
    }

    public final void u(long j) {
        this.n.remove(Long.valueOf(j));
        this.j.remove(Long.valueOf(j));
        B();
        ws7.f(this.C.a).k(ws7.x2, Long.valueOf(this.c), Long.valueOf(this.b.id), Boolean.FALSE);
    }

    public final void v(l5 l5Var, long j, csd csdVar) {
        boolean z;
        this.c = j;
        this.C = l5Var;
        tyb tybVar = this.b;
        tyb tybVar2 = csdVar.call;
        d0f.a(tybVar, tybVar2);
        this.b = tybVar2;
        int i = tybVar2.record_start_date;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        int size = csdVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            xyb xybVar = csdVar.participants.get(i2);
            this.d.k(z77.G1(xybVar.peer), xybVar);
            this.e.add(xybVar);
            o(xybVar, true);
        }
        B();
        this.s = csdVar.participants_next_offset;
        l(true);
        f();
        if (this.b.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void w(l5 l5Var, tyb tybVar) {
        boolean z;
        this.c = 0L;
        this.C = l5Var;
        d0f.a(this.b, tybVar);
        this.b = tybVar;
        if (tybVar.record_start_date != 0) {
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        B();
        l(true);
        f();
        if (tybVar.rtmp_stream) {
            g(Collections.EMPTY_LIST);
        }
    }

    public final void x() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getAccount() == this.C.a && sharedInstance.getChat() != null && sharedInstance.getChat().id == (-this.c)) {
            sharedInstance.setParticipantsVolume();
        }
    }

    public final void y(h4c h4cVar) {
        if (h4cVar == null) {
            this.J = null;
        } else if (h4cVar instanceof q4c) {
            ?? tLObject = new TLObject();
            this.J = tLObject;
            tLObject.user_id = zhf.h(this.C.a).e();
        } else if (h4cVar instanceof r4c) {
            ?? tLObject2 = new TLObject();
            this.J = tLObject2;
            tLObject2.user_id = h4cVar.user_id;
        } else if (h4cVar instanceof n4c) {
            ?? tLObject3 = new TLObject();
            this.J = tLObject3;
            tLObject3.chat_id = h4cVar.chat_id;
        } else {
            ?? tLObject4 = new TLObject();
            this.J = tLObject4;
            tLObject4.channel_id = h4cVar.channel_id;
        }
    }

    public final void z(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.call = h(this.a);
        tLMethod.title = str;
        ConnectionsManager.getInstance(this.C.a).sendRequest(tLMethod, new ad2(this, (byte) 0));
    }
}
