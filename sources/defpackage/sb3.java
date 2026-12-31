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
public final class sb3 implements pt3 {
    public final Set H;
    public int I;
    public m74 J;
    public ob3 K;
    public ob3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public sl8 P;
    public volatile c1 Q;
    public final UUID a;
    public final tk4 b;
    public final gk4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final e17 n;
    public final rfi r;
    public final tm6 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sb3(UUID uuid, gk4 gk4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, rfi rfiVar) {
        uuid.getClass();
        a7i.e("Use C.CLEARKEY_UUID instead", !w61.c.equals(uuid));
        this.a = uuid;
        this.b = cu4.d;
        this.c = gk4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = rfiVar;
        this.n = new e17((byte) 26);
        this.s = new tm6(this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(ob3 ob3Var) {
        ob3Var.p();
        if (ob3Var.p == 1) {
            it3 g = ob3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || ivh.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(ht3 ht3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ht3Var.d);
        for (int i = 0; i < ht3Var.d; i++) {
            gt3 gt3Var = ht3Var.a[i];
            if ((gt3Var.a(uuid) || (w61.d.equals(uuid) && gt3Var.a(w61.c))) && (gt3Var.e != null || z)) {
                arrayList.add(gt3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        m74 hsiVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i == 0) {
            if (this.J == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        hsiVar = new cu4(uuid);
                    } catch (hhf unused) {
                        log.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        hsiVar = new hsi((byte) 19);
                    }
                    this.J = hsiVar;
                    hsiVar.V(new b93(this));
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
                        ((ob3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final jt3 b(mt3 mt3Var, qq4 qq4Var) {
        boolean z = false;
        j(false);
        if (this.I > 0) {
            z = true;
        }
        a7i.q(z);
        this.M.getClass();
        return c(this.M, mt3Var, qq4Var, true);
    }

    public final defpackage.jt3 c(android.os.Looper r7, defpackage.mt3 r8, defpackage.qq4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb3.c(android.os.Looper, mt3, qq4, boolean):jt3");
    }

    @Override
    public final ot3 e(mt3 mt3Var, qq4 qq4Var) {
        boolean z;
        if (this.I > 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        this.M.getClass();
        rb3 rb3Var = new rb3(this, mt3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new kv2(rb3Var, qq4Var, (byte) 26));
        return rb3Var;
    }

    public final ob3 f(List list, boolean z, mt3 mt3Var) {
        this.J.getClass();
        m74 m74Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        sl8 sl8Var = this.P;
        sl8Var.getClass();
        ob3 ob3Var = new ob3(this.a, m74Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, sl8Var);
        ob3Var.d(mt3Var);
        if (this.w != -9223372036854775807L) {
            ob3Var.d(null);
        }
        return ob3Var;
    }

    public final ob3 g(List list, boolean z, mt3 mt3Var, boolean z2) {
        ob3 f = f(list, z, mt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.H;
        if (d && !set.isEmpty()) {
            vgf n = hs5.q(set).n();
            while (n.hasNext()) {
                ((jt3) n.next()).c(null);
            }
            f.c(mt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, mt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                vgf n2 = hs5.q(set2).n();
                while (n2.hasNext()) {
                    ((rb3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    vgf n3 = hs5.q(set).n();
                    while (n3.hasNext()) {
                        ((jt3) n3.next()).c(null);
                    }
                }
                f.c(mt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, mt3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            m74 m74Var = this.J;
            m74Var.getClass();
            m74Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            log.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            log.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void r(Looper looper, sl8 sl8Var) {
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
                a7i.q(z);
                this.N.getClass();
            }
        }
        this.P = sl8Var;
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
                ((ob3) arrayList.get(i2)).c(null);
            }
        }
        vgf n = hs5.q(this.y).n();
        while (n.hasNext()) {
            ((rb3) n.next()).release();
        }
        i();
    }

    @Override
    public final int z(qq4 qq4Var) {
        j(false);
        m74 m74Var = this.J;
        m74Var.getClass();
        int I0 = m74Var.I0();
        ht3 ht3Var = qq4Var.x;
        if (ht3Var == null) {
            int h = rj7.h(qq4Var.t);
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
            if (h(ht3Var, uuid, true).isEmpty()) {
                if (ht3Var.d == 1 && ht3Var.a[0].a(w61.c)) {
                    log.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ht3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return I0;
    }
}
