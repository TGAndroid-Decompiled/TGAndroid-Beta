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
public final class dg3 implements fy3 {
    public final Set H;
    public int I;
    public bd4 J;
    public zf3 K;
    public zf3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public ex8 P;
    public volatile c1 Q;
    public final UUID a;
    public final ar4 b;
    public final mq4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final sa7 n;
    public final yhg r;
    public final g4a s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public dg3(UUID uuid, mq4 mq4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, yhg yhgVar) {
        uuid.getClass();
        i4h.e("Use C.CLEARKEY_UUID instead", !l81.c.equals(uuid));
        this.a = uuid;
        this.b = r05.d;
        this.c = mq4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = yhgVar;
        this.n = new sa7((byte) 21);
        this.s = new g4a(this, (byte) 29);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(zf3 zf3Var) {
        zf3Var.p();
        if (zf3Var.p == 1) {
            yx3 g = zf3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || org.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(xx3 xx3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(xx3Var.d);
        for (int i = 0; i < xx3Var.d; i++) {
            wx3 wx3Var = xx3Var.a[i];
            if ((wx3Var.a(uuid) || (l81.d.equals(uuid) && wx3Var.a(l81.c))) && (wx3Var.e != null || z)) {
                arrayList.add(wx3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final int C0(cx4 cx4Var) {
        j(false);
        bd4 bd4Var = this.J;
        bd4Var.getClass();
        int z = bd4Var.z();
        xx3 xx3Var = cx4Var.x;
        if (xx3Var == null) {
            int h = vt7.h(cx4Var.t);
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
            if (h(xx3Var, uuid, true).isEmpty()) {
                if (xx3Var.d == 1 && xx3Var.a[0].a(l81.c)) {
                    rmf.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = xx3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return z;
    }

    @Override
    public final void N(Looper looper, ex8 ex8Var) {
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
                i4h.q(z);
                this.N.getClass();
            }
        }
        this.P = ex8Var;
    }

    public final defpackage.zx3 a(android.os.Looper r7, defpackage.cy3 r8, defpackage.cx4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg3.a(android.os.Looper, cy3, cx4, boolean):zx3");
    }

    public final zf3 c(List list, boolean z, cy3 cy3Var) {
        this.J.getClass();
        bd4 bd4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        ex8 ex8Var = this.P;
        ex8Var.getClass();
        zf3 zf3Var = new zf3(this.a, bd4Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, ex8Var);
        zf3Var.d(cy3Var);
        if (this.w != -9223372036854775807L) {
            zf3Var.d(null);
        }
        return zf3Var;
    }

    @Override
    public final void d() {
        bd4 ihhVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i == 0) {
            if (this.J == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        try {
                            ihhVar = new r05(uuid);
                        } catch (UnsupportedSchemeException e) {
                            throw new Exception(e);
                        }
                    } catch (Exception e2) {
                        throw new Exception(e2);
                    }
                } catch (vee unused) {
                    rmf.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    ihhVar = new ihh((byte) 19);
                }
                this.J = ihhVar;
                ihhVar.s(new mgf(this, (byte) 28));
            } else if (this.w != -9223372036854775807L) {
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.x;
                    if (i2 < arrayList.size()) {
                        ((zf3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final zf3 e(List list, boolean z, cy3 cy3Var, boolean z2) {
        zf3 c = c(list, z, cy3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            jee n = f16.q(set).n();
            while (n.hasNext()) {
                ((zx3) n.next()).c(null);
            }
            c.c(cy3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, cy3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                jee n2 = f16.q(set2).n();
                while (n2.hasNext()) {
                    ((cg3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    jee n3 = f16.q(set).n();
                    while (n3.hasNext()) {
                        ((zx3) n3.next()).c(null);
                    }
                }
                c.c(cy3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, cy3Var);
            }
        }
        return c;
    }

    @Override
    public final zx3 f(cy3 cy3Var, cx4 cx4Var) {
        boolean z = false;
        j(false);
        if (this.I > 0) {
            z = true;
        }
        i4h.q(z);
        this.M.getClass();
        return a(this.M, cy3Var, cx4Var, true);
    }

    @Override
    public final ey3 g(cy3 cy3Var, cx4 cx4Var) {
        boolean z;
        if (this.I > 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        this.M.getClass();
        cg3 cg3Var = new cg3(this, cy3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new sz2(cg3Var, cx4Var, (byte) 26));
        return cg3Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            bd4 bd4Var = this.J;
            bd4Var.getClass();
            bd4Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            rmf.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            rmf.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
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
                ((zf3) arrayList.get(i2)).c(null);
            }
        }
        jee n = f16.q(this.y).n();
        while (n.hasNext()) {
            ((cg3) n.next()).release();
        }
        i();
    }
}
