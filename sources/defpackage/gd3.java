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
public final class gd3 implements ev3 {
    public final Set H;
    public int I;
    public m94 J;
    public cd3 K;
    public cd3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public uo8 P;
    public volatile c1 Q;
    public final UUID a;
    public final fn4 b;
    public final sm4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final fj2 n;
    public final k4i r;
    public final u6g s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public gd3(UUID uuid, sm4 sm4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, k4i k4iVar) {
        uuid.getClass();
        evh.e("Use C.CLEARKEY_UUID instead", !h71.c.equals(uuid));
        this.a = uuid;
        this.b = rw4.d;
        this.c = sm4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = k4iVar;
        this.n = new fj2((byte) 25);
        this.s = new u6g(this);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean e(cd3 cd3Var) {
        cd3Var.p();
        if (cd3Var.p == 1) {
            xu3 g = cd3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || oih.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(wu3 wu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(wu3Var.d);
        for (int i = 0; i < wu3Var.d; i++) {
            vu3 vu3Var = wu3Var.a[i];
            if ((vu3Var.a(uuid) || (h71.d.equals(uuid) && vu3Var.a(h71.c))) && (vu3Var.e != null || z)) {
                arrayList.add(vu3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        m94 chiVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i == 0) {
            if (this.J == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        chiVar = new rw4(uuid);
                    } catch (m5f unused) {
                        cdg.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        chiVar = new chi((byte) 19);
                    }
                    this.J = chiVar;
                    chiVar.s(new pp6(this, (byte) 29));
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

    @Override
    public final yu3 b(bv3 bv3Var, dt4 dt4Var) {
        boolean z = false;
        j(false);
        if (this.I > 0) {
            z = true;
        }
        evh.q(z);
        this.M.getClass();
        return c(this.M, bv3Var, dt4Var, true);
    }

    public final defpackage.yu3 c(android.os.Looper r7, defpackage.bv3 r8, defpackage.dt4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd3.c(android.os.Looper, bv3, dt4, boolean):yu3");
    }

    @Override
    public final dv3 d(bv3 bv3Var, dt4 dt4Var) {
        boolean z;
        if (this.I > 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        this.M.getClass();
        fd3 fd3Var = new fd3(this, bv3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new yw2(fd3Var, dt4Var, (byte) 26));
        return fd3Var;
    }

    public final cd3 f(List list, boolean z, bv3 bv3Var) {
        this.J.getClass();
        m94 m94Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        uo8 uo8Var = this.P;
        uo8Var.getClass();
        cd3 cd3Var = new cd3(this.a, m94Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, uo8Var);
        cd3Var.d(bv3Var);
        if (this.w != -9223372036854775807L) {
            cd3Var.d(null);
        }
        return cd3Var;
    }

    public final cd3 g(List list, boolean z, bv3 bv3Var, boolean z2) {
        cd3 f = f(list, z, bv3Var);
        boolean e = e(f);
        int i = this.w;
        Set set = this.H;
        if (e && !set.isEmpty()) {
            b5f n = pv5.q(set).n();
            while (n.hasNext()) {
                ((yu3) n.next()).c(null);
            }
            f.c(bv3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, bv3Var);
        }
        if (e(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                b5f n2 = pv5.q(set2).n();
                while (n2.hasNext()) {
                    ((fd3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    b5f n3 = pv5.q(set).n();
                    while (n3.hasNext()) {
                        ((yu3) n3.next()).c(null);
                    }
                }
                f.c(bv3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, bv3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            m94 m94Var = this.J;
            m94Var.getClass();
            m94Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            cdg.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            cdg.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void o(Looper looper, uo8 uo8Var) {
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
                evh.q(z);
                this.N.getClass();
            }
        }
        this.P = uo8Var;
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
                ((cd3) arrayList.get(i2)).c(null);
            }
        }
        b5f n = pv5.q(this.y).n();
        while (n.hasNext()) {
            ((fd3) n.next()).release();
        }
        i();
    }

    @Override
    public final int v(dt4 dt4Var) {
        j(false);
        m94 m94Var = this.J;
        m94Var.getClass();
        int F0 = m94Var.F0();
        wu3 wu3Var = dt4Var.x;
        if (wu3Var == null) {
            int h = sm7.h(dt4Var.t);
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
            if (h(wu3Var, uuid, true).isEmpty()) {
                if (wu3Var.d == 1 && wu3Var.a[0].a(h71.c)) {
                    cdg.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = wu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return F0;
    }
}
