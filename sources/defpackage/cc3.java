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
public final class cc3 implements xs3 {
    public final Set E;
    public int F;
    public k74 G;
    public zb3 H;
    public zb3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public wk8 M;
    public volatile d1 N;
    public final UUID a;
    public final kk4 b;
    public final wj4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ni2 n;
    public final qcf r;
    public final tr9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public cc3(UUID uuid, wj4 wj4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, qcf qcfVar) {
        uuid.getClass();
        x1f.e("Use C.CLEARKEY_UUID instead", !a61.c.equals(uuid));
        this.a = uuid;
        this.b = pt4.d;
        this.c = wj4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = qcfVar;
        this.n = new ni2((byte) 21);
        this.s = new tr9(this, (byte) 28);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(zb3 zb3Var) {
        zb3Var.p();
        if (zb3Var.p == 1) {
            qs3 g = zb3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || ipe.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(ps3 ps3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ps3Var.d);
        for (int i = 0; i < ps3Var.d; i++) {
            os3 os3Var = ps3Var.a[i];
            if ((os3Var.a(uuid) || (a61.d.equals(uuid) && os3Var.a(a61.c))) && (os3Var.e != null || z)) {
                arrayList.add(os3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        k74 jpfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        jpfVar = new pt4(uuid);
                    } catch (jfc unused) {
                        ald.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        jpfVar = new jpf((byte) 18);
                    }
                    this.G = jpfVar;
                    jpfVar.m(new red(this));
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
                        ((zb3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.rs3 b(android.os.Looper r7, defpackage.us3 r8, defpackage.kq4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc3.b(android.os.Looper, us3, kq4, boolean):rs3");
    }

    @Override
    public final rs3 c(us3 us3Var, kq4 kq4Var) {
        boolean z = false;
        j(false);
        if (this.F > 0) {
            z = true;
        }
        x1f.p(z);
        this.J.getClass();
        return b(this.J, us3Var, kq4Var, true);
    }

    public final zb3 e(List list, boolean z, us3 us3Var) {
        this.G.getClass();
        k74 k74Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        wk8 wk8Var = this.M;
        wk8Var.getClass();
        zb3 zb3Var = new zb3(this.a, k74Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, wk8Var);
        zb3Var.d(us3Var);
        if (this.w != -9223372036854775807L) {
            zb3Var.d(null);
        }
        return zb3Var;
    }

    @Override
    public final ws3 f(us3 us3Var, kq4 kq4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        this.J.getClass();
        bc3 bc3Var = new bc3(this, us3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new fw2(bc3Var, kq4Var, (byte) 25));
        return bc3Var;
    }

    public final zb3 g(List list, boolean z, us3 us3Var, boolean z2) {
        zb3 e = e(list, z, us3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            yec n = bs5.q(set).n();
            while (n.hasNext()) {
                ((rs3) n.next()).c(null);
            }
            e.c(us3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, us3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                yec n2 = bs5.q(set2).n();
                while (n2.hasNext()) {
                    ((bc3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    yec n3 = bs5.q(set).n();
                    while (n3.hasNext()) {
                        ((rs3) n3.next()).c(null);
                    }
                }
                e.c(us3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, us3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            k74 k74Var = this.G;
            k74Var.getClass();
            k74Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            ald.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            ald.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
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
                ((zb3) arrayList.get(i2)).c(null);
            }
        }
        yec n = bs5.q(this.y).n();
        while (n.hasNext()) {
            ((bc3) n.next()).release();
        }
        i();
    }

    @Override
    public final void w(Looper looper, wk8 wk8Var) {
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
                x1f.p(z);
                this.K.getClass();
            }
        }
        this.M = wk8Var;
    }

    @Override
    public final int x(kq4 kq4Var) {
        j(false);
        k74 k74Var = this.G;
        k74Var.getClass();
        int w = k74Var.w();
        ps3 ps3Var = kq4Var.x;
        if (ps3Var == null) {
            int h = pj7.h(kq4Var.t);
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
            if (h(ps3Var, uuid, true).isEmpty()) {
                if (ps3Var.d == 1 && ps3Var.a[0].a(a61.c)) {
                    ald.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ps3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return w;
    }
}
