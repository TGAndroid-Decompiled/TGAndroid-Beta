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
public final class ed3 implements yt3 {
    public final Set E;
    public int F;
    public l84 G;
    public ad3 H;
    public ad3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public zn8 M;
    public volatile d1 N;
    public final UUID a;
    public final ul4 b;
    public final hl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final jj2 n;
    public final wff r;
    public final dd3 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public ed3(UUID uuid, hl4 hl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, wff wffVar) {
        uuid.getClass();
        g5f.e("Use C.CLEARKEY_UUID instead", !x61.c.equals(uuid));
        this.a = uuid;
        this.b = yu4.d;
        this.c = hl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = wffVar;
        this.n = new jj2((byte) 20);
        this.s = new dd3(this, (byte) 0);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(ad3 ad3Var) {
        ad3Var.p();
        if (ad3Var.p == 1) {
            rt3 g = ad3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || nse.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList i(qt3 qt3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(qt3Var.d);
        for (int i = 0; i < qt3Var.d; i++) {
            pt3 pt3Var = qt3Var.a[i];
            if ((pt3Var.a(uuid) || (x61.d.equals(uuid) && pt3Var.a(x61.c))) && (pt3Var.e != null || z)) {
                arrayList.add(pt3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        l84 psfVar;
        k(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        psfVar = new yu4(uuid);
                    } catch (mic unused) {
                        hod.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        psfVar = new psf((byte) 18);
                    }
                    this.G = psfVar;
                    psfVar.l(new xhd(this));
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
                        ((ad3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.st3 b(android.os.Looper r7, defpackage.vt3 r8, defpackage.sr4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.b(android.os.Looper, vt3, sr4, boolean):st3");
    }

    @Override
    public final st3 c(vt3 vt3Var, sr4 sr4Var) {
        boolean z = false;
        k(false);
        if (this.F > 0) {
            z = true;
        }
        g5f.p(z);
        this.J.getClass();
        return b(this.J, vt3Var, sr4Var, true);
    }

    @Override
    public final xt3 e(vt3 vt3Var, sr4 sr4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        this.J.getClass();
        cd3 cd3Var = new cd3(this, vt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new gx2(cd3Var, sr4Var, (byte) 26));
        return cd3Var;
    }

    public final ad3 f(List list, boolean z, vt3 vt3Var) {
        this.G.getClass();
        l84 l84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        zn8 zn8Var = this.M;
        zn8Var.getClass();
        ad3 ad3Var = new ad3(this.a, l84Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, zn8Var);
        ad3Var.d(vt3Var);
        if (this.w != -9223372036854775807L) {
            ad3Var.d(null);
        }
        return ad3Var;
    }

    public final ad3 g(List list, boolean z, vt3 vt3Var, boolean z2) {
        ad3 f = f(list, z, vt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            bic n = nu5.q(set).n();
            while (n.hasNext()) {
                ((st3) n.next()).c(null);
            }
            f.c(vt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, vt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                bic n2 = nu5.q(set2).n();
                while (n2.hasNext()) {
                    ((cd3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    bic n3 = nu5.q(set).n();
                    while (n3.hasNext()) {
                        ((st3) n3.next()).c(null);
                    }
                }
                f.c(vt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, vt3Var);
            }
        }
        return f;
    }

    @Override
    public final void h(Looper looper, zn8 zn8Var) {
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
                g5f.p(z);
                this.K.getClass();
            }
        }
        this.M = zn8Var;
    }

    public final void j() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            l84 l84Var = this.G;
            l84Var.getClass();
            l84Var.release();
            this.G = null;
        }
    }

    public final void k(boolean z) {
        if (z && this.J == null) {
            hod.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            hod.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void release() {
        k(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ad3) arrayList.get(i2)).c(null);
            }
        }
        bic n = nu5.q(this.y).n();
        while (n.hasNext()) {
            ((cd3) n.next()).release();
        }
        j();
    }

    @Override
    public final int x(sr4 sr4Var) {
        k(false);
        l84 l84Var = this.G;
        l84Var.getClass();
        int t = l84Var.t();
        qt3 qt3Var = sr4Var.x;
        if (qt3Var == null) {
            int h = tl7.h(sr4Var.t);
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
            if (i(qt3Var, uuid, true).isEmpty()) {
                if (qt3Var.d == 1 && qt3Var.a[0].a(x61.c)) {
                    hod.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = qt3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
