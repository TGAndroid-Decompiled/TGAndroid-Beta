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
public final class lg3 implements ly3 {
    public final Set H;
    public int I;
    public id4 J;
    public hg3 K;
    public hg3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public jx8 P;
    public volatile c1 Q;
    public final UUID a;
    public final jr4 b;
    public final vq4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ab7 n;
    public final sye r;
    public final fxd s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public lg3(UUID uuid, vq4 vq4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, sye syeVar) {
        uuid.getClass();
        alf.e("Use C.CLEARKEY_UUID instead", !r81.c.equals(uuid));
        this.a = uuid;
        this.b = x05.d;
        this.c = vq4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = syeVar;
        this.n = new ab7((byte) 21);
        this.s = new fxd(this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(hg3 hg3Var) {
        hg3Var.p();
        if (hg3Var.p == 1) {
            ey3 g = hg3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || h8f.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList f(dy3 dy3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(dy3Var.d);
        for (int i = 0; i < dy3Var.d; i++) {
            cy3 cy3Var = dy3Var.a[i];
            if ((cy3Var.a(uuid) || (r81.d.equals(uuid) && cy3Var.a(r81.c))) && (cy3Var.e != null || z)) {
                arrayList.add(cy3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final int E0(ix4 ix4Var) {
        j(false);
        id4 id4Var = this.J;
        id4Var.getClass();
        int B = id4Var.B();
        dy3 dy3Var = ix4Var.x;
        if (dy3Var == null) {
            int h = zt7.h(ix4Var.t);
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
            if (f(dy3Var, uuid, true).isEmpty()) {
                if (dy3Var.d == 1 && dy3Var.a[0].a(r81.c)) {
                    j3e.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = dy3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return B;
    }

    public final defpackage.fy3 a(android.os.Looper r7, defpackage.iy3 r8, defpackage.ix4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg3.a(android.os.Looper, iy3, ix4, boolean):fy3");
    }

    public final hg3 c(List list, boolean z, iy3 iy3Var) {
        this.J.getClass();
        id4 id4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        jx8 jx8Var = this.P;
        jx8Var.getClass();
        hg3 hg3Var = new hg3(this.a, id4Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, jx8Var);
        hg3Var.d(iy3Var);
        if (this.w != -9223372036854775807L) {
            hg3Var.d(null);
        }
        return hg3Var;
    }

    @Override
    public final void d() {
        id4 cyfVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i == 0) {
            if (this.J == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        cyfVar = new x05(uuid);
                    } catch (qvc unused) {
                        j3e.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        cyfVar = new cyf((byte) 19);
                    }
                    this.J = cyfVar;
                    cyfVar.e(new ew6(this));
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
                        ((hg3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final hg3 e(List list, boolean z, iy3 iy3Var, boolean z2) {
        hg3 c = c(list, z, iy3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            fvc n = n16.q(set).n();
            while (n.hasNext()) {
                ((fy3) n.next()).c(null);
            }
            c.c(iy3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, iy3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                fvc n2 = n16.q(set2).n();
                while (n2.hasNext()) {
                    ((jg3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    fvc n3 = n16.q(set).n();
                    while (n3.hasNext()) {
                        ((fy3) n3.next()).c(null);
                    }
                }
                c.c(iy3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, iy3Var);
            }
        }
        return c;
    }

    @Override
    public final fy3 g(iy3 iy3Var, ix4 ix4Var) {
        boolean z = false;
        j(false);
        if (this.I > 0) {
            z = true;
        }
        alf.q(z);
        this.M.getClass();
        return a(this.M, iy3Var, ix4Var, true);
    }

    @Override
    public final ky3 h(iy3 iy3Var, ix4 ix4Var) {
        boolean z;
        if (this.I > 0) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        this.M.getClass();
        jg3 jg3Var = new jg3(this, iy3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new a03(jg3Var, ix4Var, (byte) 26));
        return jg3Var;
    }

    @Override
    public final void h0(Looper looper, jx8 jx8Var) {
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
                alf.q(z);
                this.N.getClass();
            }
        }
        this.P = jx8Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            id4 id4Var = this.J;
            id4Var.getClass();
            id4Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            j3e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            j3e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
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
                ((hg3) arrayList.get(i2)).c(null);
            }
        }
        fvc n = n16.q(this.y).n();
        while (n.hasNext()) {
            ((jg3) n.next()).release();
        }
        i();
    }
}
