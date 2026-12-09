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
public final class gd3 implements au3 {
    public final Set E;
    public int F;
    public m84 G;
    public cd3 H;
    public cd3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public jo8 M;
    public volatile d1 N;
    public final UUID a;
    public final ul4 b;
    public final hl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final jj2 n;
    public final egf r;
    public final fid s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public gd3(UUID uuid, hl4 hl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, egf egfVar) {
        uuid.getClass();
        p5f.e("Use C.CLEARKEY_UUID instead", !x61.c.equals(uuid));
        this.a = uuid;
        this.b = av4.d;
        this.c = hl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = egfVar;
        this.n = new jj2((byte) 20);
        this.s = new fid(this, (byte) 28);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(cd3 cd3Var) {
        cd3Var.p();
        if (cd3Var.p == 1) {
            tt3 g = cd3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || vse.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList i(st3 st3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(st3Var.d);
        for (int i = 0; i < st3Var.d; i++) {
            rt3 rt3Var = st3Var.a[i];
            if ((rt3Var.a(uuid) || (x61.d.equals(uuid) && rt3Var.a(x61.c))) && (rt3Var.e != null || z)) {
                arrayList.add(rt3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        m84 xsfVar;
        k(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        xsfVar = new av4(uuid);
                    } catch (wic unused) {
                        ood.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        xsfVar = new xsf((byte) 18);
                    }
                    this.G = xsfVar;
                    xsfVar.f(new oo6(this));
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
                        ((cd3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.ut3 b(android.os.Looper r7, defpackage.xt3 r8, defpackage.ur4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd3.b(android.os.Looper, xt3, ur4, boolean):ut3");
    }

    @Override
    public final ut3 c(xt3 xt3Var, ur4 ur4Var) {
        boolean z = false;
        k(false);
        if (this.F > 0) {
            z = true;
        }
        p5f.p(z);
        this.J.getClass();
        return b(this.J, xt3Var, ur4Var, true);
    }

    @Override
    public final zt3 e(xt3 xt3Var, ur4 ur4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        this.J.getClass();
        fd3 fd3Var = new fd3(this, xt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ix2(fd3Var, ur4Var, (byte) 26));
        return fd3Var;
    }

    public final cd3 f(List list, boolean z, xt3 xt3Var) {
        this.G.getClass();
        m84 m84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        jo8 jo8Var = this.M;
        jo8Var.getClass();
        cd3 cd3Var = new cd3(this.a, m84Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, jo8Var);
        cd3Var.d(xt3Var);
        if (this.w != -9223372036854775807L) {
            cd3Var.d(null);
        }
        return cd3Var;
    }

    public final cd3 g(List list, boolean z, xt3 xt3Var, boolean z2) {
        cd3 f = f(list, z, xt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            lic n = ou5.q(set).n();
            while (n.hasNext()) {
                ((ut3) n.next()).c(null);
            }
            f.c(xt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, xt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                lic n2 = ou5.q(set2).n();
                while (n2.hasNext()) {
                    ((fd3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    lic n3 = ou5.q(set).n();
                    while (n3.hasNext()) {
                        ((ut3) n3.next()).c(null);
                    }
                }
                f.c(xt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, xt3Var);
            }
        }
        return f;
    }

    @Override
    public final void h(Looper looper, jo8 jo8Var) {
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
                p5f.p(z);
                this.K.getClass();
            }
        }
        this.M = jo8Var;
    }

    public final void j() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            m84 m84Var = this.G;
            m84Var.getClass();
            m84Var.release();
            this.G = null;
        }
    }

    public final void k(boolean z) {
        if (z && this.J == null) {
            ood.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            ood.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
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
                ((cd3) arrayList.get(i2)).c(null);
            }
        }
        lic n = ou5.q(this.y).n();
        while (n.hasNext()) {
            ((fd3) n.next()).release();
        }
        j();
    }

    @Override
    public final int x(ur4 ur4Var) {
        k(false);
        m84 m84Var = this.G;
        m84Var.getClass();
        int t = m84Var.t();
        st3 st3Var = ur4Var.x;
        if (st3Var == null) {
            int h = gm7.h(ur4Var.t);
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
            if (i(st3Var, uuid, true).isEmpty()) {
                if (st3Var.d == 1 && st3Var.a[0].a(x61.c)) {
                    ood.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = st3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
