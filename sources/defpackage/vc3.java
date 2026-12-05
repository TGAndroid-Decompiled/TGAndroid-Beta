package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
public final class vc3 implements st3 {
    public final Set E;
    public int F;
    public e84 G;
    public sc3 H;
    public sc3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public vm8 M;
    public volatile d1 N;
    public final UUID a;
    public final ol4 b;
    public final bl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final aj2 n;
    public final fff r;
    public final qt9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public vc3(UUID uuid, bl4 bl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, fff fffVar) {
        uuid.getClass();
        q4f.e("Use C.CLEARKEY_UUID instead", !n61.c.equals(uuid));
        this.a = uuid;
        this.b = ru4.d;
        this.c = bl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = fffVar;
        this.n = new aj2((byte) 21);
        this.s = new qt9(this, (byte) 28);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(sc3 sc3Var) {
        sc3Var.p();
        if (sc3Var.p == 1) {
            lt3 g = sc3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || xre.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(kt3 kt3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(kt3Var.d);
        for (int i = 0; i < kt3Var.d; i++) {
            jt3 jt3Var = kt3Var.a[i];
            if ((jt3Var.a(uuid) || (n61.d.equals(uuid) && jt3Var.a(n61.c))) && (jt3Var.e != null || z)) {
                arrayList.add(jt3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        e84 yrfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        yrfVar = new ru4(uuid);
                    } catch (vhc unused) {
                        qnd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        yrfVar = new yrf((byte) 18);
                    }
                    this.G = yrfVar;
                    yrfVar.l(new ghd(this));
                } catch (UnsupportedSchemeException e) {
                    throw new Exception(e);
                } catch (Exception e2) {
                    throw new Exception(e2);
                }
            } else if (this.w != -9223372036854775807L) {
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.x;
                    if (i2 < arrayList.size()) {
                        ((sc3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.mt3 b(android.os.Looper r7, defpackage.pt3 r8, defpackage.mr4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc3.b(android.os.Looper, pt3, mr4, boolean):mt3");
    }

    @Override
    public final mt3 c(pt3 pt3Var, mr4 mr4Var) {
        boolean z = false;
        j(false);
        if (this.F > 0) {
            z = true;
        }
        q4f.p(z);
        this.J.getClass();
        return b(this.J, pt3Var, mr4Var, true);
    }

    public final sc3 e(List list, boolean z, pt3 pt3Var) {
        this.G.getClass();
        e84 e84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        vm8 vm8Var = this.M;
        vm8Var.getClass();
        sc3 sc3Var = new sc3(this.a, e84Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, vm8Var);
        sc3Var.d(pt3Var);
        if (this.w != -9223372036854775807L) {
            sc3Var.d(null);
        }
        return sc3Var;
    }

    @Override
    public final rt3 f(pt3 pt3Var, mr4 mr4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        this.J.getClass();
        uc3 uc3Var = new uc3(this, pt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new yw2(uc3Var, mr4Var, (byte) 25));
        return uc3Var;
    }

    public final sc3 g(List list, boolean z, pt3 pt3Var, boolean z2) {
        sc3 e = e(list, z, pt3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            khc n = dt5.q(set).n();
            while (n.hasNext()) {
                ((mt3) n.next()).c(null);
            }
            e.c(pt3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, pt3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                khc n2 = dt5.q(set2).n();
                while (n2.hasNext()) {
                    ((uc3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    khc n3 = dt5.q(set).n();
                    while (n3.hasNext()) {
                        ((mt3) n3.next()).c(null);
                    }
                }
                e.c(pt3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, pt3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            e84 e84Var = this.G;
            e84Var.getClass();
            e84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            qnd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            qnd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void release() {
        j(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((sc3) arrayList.get(i2)).c(null);
            }
        }
        khc n = dt5.q(this.y).n();
        while (n.hasNext()) {
            ((uc3) n.next()).release();
        }
        i();
    }

    @Override
    public final void s(Looper looper, vm8 vm8Var) {
        boolean z;
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                if (looper2 == looper) {
                    z = true;
                } else {
                    z = false;
                }
                q4f.p(z);
                this.K.getClass();
            }
        }
        this.M = vm8Var;
    }

    @Override
    public final int x(mr4 mr4Var) {
        j(false);
        e84 e84Var = this.G;
        e84Var.getClass();
        int t = e84Var.t();
        kt3 kt3Var = mr4Var.x;
        if (kt3Var == null) {
            int h = uk7.h(mr4Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i < iArr.length) {
                    if (iArr[i] == h) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.L == null) {
            UUID uuid = this.a;
            if (h(kt3Var, uuid, true).isEmpty()) {
                if (kt3Var.d == 1 && kt3Var.a[0].a(n61.c)) {
                    qnd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = kt3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
