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
public final class vc3 implements qt3 {
    public final Set E;
    public int F;
    public e84 G;
    public sc3 H;
    public sc3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public nl8 M;
    public volatile d1 N;
    public final UUID a;
    public final dl4 b;
    public final pk4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final aj2 n;
    public final qdf r;
    public final ks9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public vc3(UUID uuid, pk4 pk4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, qdf qdfVar) {
        uuid.getClass();
        v2f.e("Use C.CLEARKEY_UUID instead", !m61.c.equals(uuid));
        this.a = uuid;
        this.b = hu4.d;
        this.c = pk4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = qdfVar;
        this.n = new aj2((byte) 21);
        this.s = new ks9(this, (byte) 27);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(sc3 sc3Var) {
        sc3Var.p();
        if (sc3Var.p == 1) {
            jt3 g = sc3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || hqe.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(it3 it3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(it3Var.d);
        for (int i = 0; i < it3Var.d; i++) {
            ht3 ht3Var = it3Var.a[i];
            if ((ht3Var.a(uuid) || (m61.d.equals(uuid) && ht3Var.a(m61.c))) && (ht3Var.e != null || z)) {
                arrayList.add(ht3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        e84 jqfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        jqfVar = new hu4(uuid);
                    } catch (fgc unused) {
                        amd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        jqfVar = new jqf((byte) 18);
                    }
                    this.G = jqfVar;
                    jqfVar.l(new rfd(this));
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

    public final defpackage.kt3 b(android.os.Looper r7, defpackage.nt3 r8, defpackage.cr4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc3.b(android.os.Looper, nt3, cr4, boolean):kt3");
    }

    @Override
    public final kt3 c(nt3 nt3Var, cr4 cr4Var) {
        boolean z = false;
        j(false);
        if (this.F > 0) {
            z = true;
        }
        v2f.p(z);
        this.J.getClass();
        return b(this.J, nt3Var, cr4Var, true);
    }

    public final sc3 e(List list, boolean z, nt3 nt3Var) {
        this.G.getClass();
        e84 e84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        nl8 nl8Var = this.M;
        nl8Var.getClass();
        sc3 sc3Var = new sc3(this.a, e84Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, nl8Var);
        sc3Var.d(nt3Var);
        if (this.w != -9223372036854775807L) {
            sc3Var.d(null);
        }
        return sc3Var;
    }

    @Override
    public final pt3 f(nt3 nt3Var, cr4 cr4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        this.J.getClass();
        uc3 uc3Var = new uc3(this, nt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new yw2(uc3Var, cr4Var, (byte) 25));
        return uc3Var;
    }

    public final sc3 g(List list, boolean z, nt3 nt3Var, boolean z2) {
        sc3 e = e(list, z, nt3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            ufc n = us5.q(set).n();
            while (n.hasNext()) {
                ((kt3) n.next()).c(null);
            }
            e.c(nt3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, nt3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                ufc n2 = us5.q(set2).n();
                while (n2.hasNext()) {
                    ((uc3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    ufc n3 = us5.q(set).n();
                    while (n3.hasNext()) {
                        ((kt3) n3.next()).c(null);
                    }
                }
                e.c(nt3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, nt3Var);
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
            amd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            amd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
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
        ufc n = us5.q(this.y).n();
        while (n.hasNext()) {
            ((uc3) n.next()).release();
        }
        i();
    }

    @Override
    public final void s(Looper looper, nl8 nl8Var) {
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
                v2f.p(z);
                this.K.getClass();
            }
        }
        this.M = nl8Var;
    }

    @Override
    public final int x(cr4 cr4Var) {
        j(false);
        e84 e84Var = this.G;
        e84Var.getClass();
        int u = e84Var.u();
        it3 it3Var = cr4Var.x;
        if (it3Var == null) {
            int h = ik7.h(cr4Var.t);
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
            if (h(it3Var, uuid, true).isEmpty()) {
                if (it3Var.d == 1 && it3Var.a[0].a(m61.c)) {
                    amd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = it3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return u;
    }
}
