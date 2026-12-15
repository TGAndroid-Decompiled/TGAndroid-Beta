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
public final class sd3 implements pu3 {
    public final Set E;
    public int F;
    public c94 G;
    public od3 H;
    public od3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public fp8 M;
    public volatile d1 N;
    public final UUID a;
    public final lm4 b;
    public final wl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final vj2 n;
    public final cif r;
    public final pv2 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sd3(UUID uuid, wl4 wl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, cif cifVar) {
        uuid.getClass();
        o7f.e("Use C.CLEARKEY_UUID instead", !a71.c.equals(uuid));
        this.a = uuid;
        this.b = rv4.d;
        this.c = wl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = cifVar;
        this.n = new vj2((byte) 20);
        this.s = new pv2(this);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(od3 od3Var) {
        od3Var.p();
        if (od3Var.p == 1) {
            iu3 g = od3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || yue.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(hu3 hu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(hu3Var.d);
        for (int i = 0; i < hu3Var.d; i++) {
            gu3 gu3Var = hu3Var.a[i];
            if ((gu3Var.a(uuid) || (a71.d.equals(uuid) && gu3Var.a(a71.c))) && (gu3Var.e != null || z)) {
                arrayList.add(gu3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        c94 wufVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            int i2 = 0;
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        try {
                            wufVar = new rv4(uuid);
                        } catch (Exception e) {
                            throw new Exception(e);
                        }
                    } catch (UnsupportedSchemeException e2) {
                        throw new Exception(e2);
                    }
                } catch (qkc unused) {
                    nqd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    wufVar = new wuf((byte) 18);
                }
                this.G = wufVar;
                wufVar.k(new pd3(this, (byte) 0));
            } else if (this.w == -9223372036854775807L) {
            } else {
                while (true) {
                    ArrayList arrayList = this.x;
                    if (i2 < arrayList.size()) {
                        ((od3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.ju3 b(android.os.Looper r7, defpackage.mu3 r8, defpackage.is4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd3.b(android.os.Looper, mu3, is4, boolean):ju3");
    }

    @Override
    public final ju3 c(mu3 mu3Var, is4 is4Var) {
        boolean z = false;
        j(false);
        if (this.F > 0) {
            z = true;
        }
        o7f.p(z);
        this.J.getClass();
        return b(this.J, mu3Var, is4Var, true);
    }

    @Override
    public final ou3 e(mu3 mu3Var, is4 is4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        o7f.p(z);
        this.J.getClass();
        rd3 rd3Var = new rd3(this, mu3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ty2(rd3Var, is4Var, (byte) 24));
        return rd3Var;
    }

    public final od3 f(List list, boolean z, mu3 mu3Var) {
        this.G.getClass();
        c94 c94Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        fp8 fp8Var = this.M;
        fp8Var.getClass();
        od3 od3Var = new od3(this.a, c94Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, fp8Var);
        od3Var.d(mu3Var);
        if (this.w != -9223372036854775807L) {
            od3Var.d(null);
        }
        return od3Var;
    }

    public final od3 g(List list, boolean z, mu3 mu3Var, boolean z2) {
        od3 f = f(list, z, mu3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            fkc n = nv5.q(set).n();
            while (n.hasNext()) {
                ((ju3) n.next()).c(null);
            }
            f.c(mu3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, mu3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                fkc n2 = nv5.q(set2).n();
                while (n2.hasNext()) {
                    ((rd3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    fkc n3 = nv5.q(set).n();
                    while (n3.hasNext()) {
                        ((ju3) n3.next()).c(null);
                    }
                }
                f.c(mu3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, mu3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            c94 c94Var = this.G;
            c94Var.getClass();
            c94Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            nqd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            nqd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void n(Looper looper, fp8 fp8Var) {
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
                o7f.p(z);
                this.K.getClass();
            }
        }
        this.M = fp8Var;
    }

    @Override
    public final int o(is4 is4Var) {
        j(false);
        c94 c94Var = this.G;
        c94Var.getClass();
        int v = c94Var.v();
        hu3 hu3Var = is4Var.x;
        if (hu3Var == null) {
            int h = wm7.h(is4Var.t);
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
            if (h(hu3Var, uuid, true).isEmpty()) {
                if (hu3Var.d == 1 && hu3Var.a[0].a(a71.c)) {
                    nqd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = hu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return v;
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
                ((od3) arrayList.get(i2)).c(null);
            }
        }
        fkc n = nv5.q(this.y).n();
        while (n.hasNext()) {
            ((rd3) n.next()).release();
        }
        i();
    }
}
