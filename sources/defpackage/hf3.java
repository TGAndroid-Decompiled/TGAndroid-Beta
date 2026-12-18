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
public final class hf3 implements dx3 {
    public final Set H;
    public int I;
    public cc4 J;
    public ef3 K;
    public ef3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public wv8 P;
    public volatile c1 Q;
    public final UUID a;
    public final cq4 b;
    public final pp4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final yk2 n;
    public final ewe r;
    public final sud s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public hf3(UUID uuid, pp4 pp4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, ewe eweVar) {
        uuid.getClass();
        nif.e("Use C.CLEARKEY_UUID instead", !r71.c.equals(uuid));
        this.a = uuid;
        this.b = sz4.d;
        this.c = pp4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = eweVar;
        this.n = new yk2((byte) 22);
        this.s = new sud(this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(ef3 ef3Var) {
        ef3Var.p();
        if (ef3Var.p == 1) {
            ww3 g = ef3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || u5f.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(vw3 vw3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(vw3Var.d);
        for (int i = 0; i < vw3Var.d; i++) {
            uw3 uw3Var = vw3Var.a[i];
            if ((uw3Var.a(uuid) || (r71.d.equals(uuid) && uw3Var.a(r71.c))) && (uw3Var.e != null || z)) {
                arrayList.add(uw3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final int X0(ew4 ew4Var) {
        j(false);
        cc4 cc4Var = this.J;
        cc4Var.getClass();
        int C = cc4Var.C();
        vw3 vw3Var = ew4Var.x;
        if (vw3Var == null) {
            int h = ns7.h(ew4Var.t);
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
        } else if (this.O == null) {
            UUID uuid = this.a;
            if (h(vw3Var, uuid, true).isEmpty()) {
                if (vw3Var.d == 1 && vw3Var.a[0].a(r71.c)) {
                    v0e.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = vw3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return C;
    }

    public final defpackage.xw3 a(android.os.Looper r7, defpackage.ax3 r8, defpackage.ew4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.a(android.os.Looper, ax3, ew4, boolean):xw3");
    }

    public final ef3 c(List list, boolean z, ax3 ax3Var) {
        this.J.getClass();
        cc4 cc4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        wv8 wv8Var = this.P;
        wv8Var.getClass();
        ef3 ef3Var = new ef3(this.a, cc4Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, wv8Var);
        ef3Var.d(ax3Var);
        if (this.w != -9223372036854775807L) {
            ef3Var.d(null);
        }
        return ef3Var;
    }

    @Override
    public final void d() {
        cc4 pvfVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i == 0) {
            if (this.J == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        pvfVar = new sz4(uuid);
                    } catch (itc unused) {
                        v0e.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        pvfVar = new pvf((byte) 19);
                    }
                    this.J = pvfVar;
                    pvfVar.e(new uu6(this));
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
                        ((ef3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final ef3 e(List list, boolean z, ax3 ax3Var, boolean z2) {
        ef3 c = c(list, z, ax3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            xsc n = g06.q(set).n();
            while (n.hasNext()) {
                ((xw3) n.next()).c(null);
            }
            c.c(ax3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, ax3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                xsc n2 = g06.q(set2).n();
                while (n2.hasNext()) {
                    ((gf3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    xsc n3 = g06.q(set).n();
                    while (n3.hasNext()) {
                        ((xw3) n3.next()).c(null);
                    }
                }
                c.c(ax3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, ax3Var);
            }
        }
        return c;
    }

    @Override
    public final xw3 f(ax3 ax3Var, ew4 ew4Var) {
        boolean z = false;
        j(false);
        if (this.I > 0) {
            z = true;
        }
        nif.q(z);
        this.M.getClass();
        return a(this.M, ax3Var, ew4Var, true);
    }

    @Override
    public final cx3 g(ax3 ax3Var, ew4 ew4Var) {
        boolean z;
        if (this.I > 0) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        this.M.getClass();
        gf3 gf3Var = new gf3(this, ax3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new xy2(gf3Var, ew4Var, (byte) 25));
        return gf3Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            cc4 cc4Var = this.J;
            cc4Var.getClass();
            cc4Var.release();
            this.J = null;
        }
    }

    @Override
    public final void i0(Looper looper, wv8 wv8Var) {
        boolean z;
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                if (looper2 == looper) {
                    z = true;
                } else {
                    z = false;
                }
                nif.q(z);
                this.N.getClass();
            }
        }
        this.P = wv8Var;
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            v0e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            v0e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void release() {
        j(true);
        int i = this.I - 1;
        this.I = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ef3) arrayList.get(i2)).c(null);
            }
        }
        xsc n = g06.q(this.y).n();
        while (n.hasNext()) {
            ((gf3) n.next()).release();
        }
        i();
    }
}
