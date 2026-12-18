package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
public final class cc9 implements x57, re4, km6, om6, l9a {
    public static final Map o0;
    public static final ew4 p0;
    public final p97 H;
    public final kv2 I;
    public final wb9 J;
    public final wb9 K;
    public final Handler L;
    public w57 M;
    public ww5 N;
    public yb9[] O;
    public m9a[] P;
    public bc9[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public zpa V;
    public sfa W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final ib3 b;
    public boolean b0;
    public final dx3 c;
    public boolean c0;
    public final ewe d;
    public boolean d0;
    public final lq e;
    public boolean e0;
    public final ax3 f;
    public int f0;
    public final ArrayList g0;
    public final ec9 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final re3 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final ew4 w;
    public final long x;
    public final p97 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        dw4 dw4Var = new dw4();
        dw4Var.a = "icy";
        dw4Var.s = ns7.n("application/x-icy");
        p0 = new ew4(dw4Var);
    }

    public cc9(Uri uri, ib3 ib3Var, p97 p97Var, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, ec9 ec9Var, re3 re3Var, String str, int i, ew4 ew4Var, long j, pp9 pp9Var) {
        p97 p97Var2;
        this.a = uri;
        this.b = ib3Var;
        this.c = dx3Var;
        this.f = ax3Var;
        this.d = eweVar;
        this.e = lqVar;
        this.h = ec9Var;
        this.n = re3Var;
        this.r = str;
        this.s = i;
        this.w = ew4Var;
        if (pp9Var != null) {
            p97Var2 = new p97(pp9Var, (byte) 5);
        } else {
            p97Var2 = new p97("ProgressiveMediaPeriod");
        }
        this.y = p97Var2;
        this.H = p97Var;
        this.x = j;
        this.I = new kv2();
        this.J = new wb9(this, (byte) 1);
        this.K = new wb9(this, (byte) 2);
        this.L = ovc.r(null);
        this.Q = new bc9[0];
        this.P = new m9a[0];
        this.O = new yb9[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final rkc A(bc9 bc9Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (bc9Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            v0e.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + bc9Var.a + ") after finishing tracks.");
            return new eu3();
        }
        m9a m9aVar = new m9a(this.n, this.c, this.f);
        yb9 yb9Var = new yb9(m9aVar);
        m9aVar.f = this;
        int i2 = length + 1;
        bc9[] bc9VarArr = (bc9[]) Arrays.copyOf(this.Q, i2);
        bc9VarArr[length] = bc9Var;
        String str = ovc.a;
        this.Q = bc9VarArr;
        m9a[] m9aVarArr = (m9a[]) Arrays.copyOf(this.P, i2);
        m9aVarArr[length] = m9aVar;
        this.P = m9aVarArr;
        yb9[] yb9VarArr = (yb9[]) Arrays.copyOf(this.O, i2);
        yb9VarArr[length] = yb9Var;
        this.O = yb9VarArr;
        return yb9Var;
    }

    public final void B(sfa sfaVar) {
        sfa ke0Var;
        boolean z;
        if (this.N == null) {
            ke0Var = sfaVar;
        } else {
            ke0Var = new ke0(-9223372036854775807L);
        }
        this.W = ke0Var;
        this.X = sfaVar.h();
        byte b = 1;
        if (!this.h0 && sfaVar.h() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (z) {
            b = 7;
        }
        this.Z = b;
        if (this.S) {
            this.h.v(this.X, sfaVar, z);
        } else {
            r();
        }
    }

    public final void C() {
        zb9 zb9Var = new zb9(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            nif.q(p());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            sfa sfaVar = this.W;
            sfaVar.getClass();
            long j2 = sfaVar.f(this.j0).a.b;
            long j3 = this.j0;
            zb9Var.h.a = j2;
            zb9Var.s = j3;
            zb9Var.r = true;
            zb9Var.y = false;
            for (m9a m9aVar : this.P) {
                m9aVar.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = g();
        this.y.A0(zb9Var, this, this.d.f(this.Z));
    }

    public final boolean D() {
        if (!this.c0 && !p()) {
            return false;
        }
        return true;
    }

    @Override
    public final void E0() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        zb9 zb9Var = (zb9) nm6Var;
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        if (i != 0) {
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.e.v(new im6(hm6Var), 1, -1, null, 0, null, zb9Var.s, this.X, i);
    }

    @Override
    public final rkc I1(int i, int i2) {
        return A(new bc9(i, false));
    }

    @Override
    public final void S1(sfa sfaVar) {
        this.L.post(new k39(this, sfaVar, (byte) 21));
    }

    @Override
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        long min;
        int i2;
        lm6 lm6Var;
        sfa sfaVar;
        zb9 zb9Var = (zb9) nm6Var;
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        String str = ovc.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof md8) || (th instanceof FileNotFoundException) || (th instanceof ot5) || (th instanceof pm6) || ((th instanceof lb3) && ((lb3) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            lm6Var = p97.H;
        } else {
            int g = g();
            if (g > this.l0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (!this.h0 && ((sfaVar = this.W) == null || sfaVar.h() == -9223372036854775807L)) {
                if (this.S && !D()) {
                    this.k0 = true;
                    lm6Var = p97.y;
                } else {
                    this.c0 = this.S;
                    this.i0 = 0L;
                    this.l0 = 0;
                    for (m9a m9aVar : this.P) {
                        m9aVar.G(false);
                    }
                    zb9Var.h.a = 0L;
                    zb9Var.s = 0L;
                    zb9Var.r = true;
                    zb9Var.y = false;
                }
            } else {
                this.l0 = g;
            }
            lm6Var = new lm6(i2, min);
        }
        this.e.s(im6Var, 1, -1, null, 0, null, zb9Var.s, this.X, iOException, !lm6Var.a());
        return lm6Var;
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        nif.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    @Override
    public final long c(long j) {
        this.a0 = j;
        for (m9a m9aVar : this.P) {
            m9aVar.K(j);
        }
        return j;
    }

    @Override
    public final void d() {
        m9a[] m9aVarArr;
        for (m9a m9aVar : this.P) {
            m9aVar.G(true);
            xw3 xw3Var = m9aVar.h;
            if (xw3Var != null) {
                xw3Var.c(m9aVar.e);
                m9aVar.h = null;
                m9aVar.g = null;
            }
        }
        p97 p97Var = this.H;
        pe4 pe4Var = (pe4) p97Var.c;
        if (pe4Var != null) {
            pe4Var.release();
            p97Var.c = null;
        }
        p97Var.d = null;
    }

    @Override
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        boolean[] zArr3;
        okc okcVar;
        id4 id4Var;
        boolean z4;
        boolean z5;
        boolean z6;
        id4[] id4VarArr2 = id4VarArr;
        long j2 = j;
        b();
        zpa zpaVar = this.V;
        okc okcVar2 = (okc) zpaVar.b;
        boolean[] zArr4 = (boolean[]) zpaVar.d;
        int i = this.f0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 < id4VarArr2.length) {
                id4 id4Var2 = id4VarArr2[i3];
                if (id4Var2 != null && Objects.equals(okcVar2.a(okcVar2.b(id4Var2.c())).d[0].t, "application/x-itut-t35")) {
                    z2 = true;
                    break;
                }
                i3++;
            } else {
                z2 = false;
                break;
            }
        }
        int i4 = 0;
        while (true) {
            int length = id4VarArr2.length;
            arrayList = this.g0;
            if (i4 >= length) {
                break;
            }
            o9a o9aVar = o9aVarArr[i4];
            if (o9aVar != null && (id4VarArr2[i4] == null || !zArr[i4] || (z2 && (o9aVar instanceof hf7)))) {
                if (o9aVar instanceof hf7) {
                    hf7 hf7Var = (hf7) o9aVar;
                    arrayList.remove(hf7Var);
                    int i5 = hf7Var.a.a;
                    nif.q(zArr4[i5]);
                    this.f0--;
                    zArr4[i5] = false;
                    int i6 = hf7Var.b.a;
                    nif.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                } else {
                    int i7 = ((ac9) o9aVar).a;
                    nif.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                }
                o9aVarArr[i4] = null;
            }
            i4++;
        }
        if (!this.b0 ? !(j2 == 0 || this.U) : i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i8 = 0;
        boolean z7 = false;
        while (i8 < id4VarArr2.length) {
            if (o9aVarArr[i8] == null && (id4Var = id4VarArr2[i8]) != null) {
                if (id4Var.length() == z) {
                    z4 = z;
                } else {
                    z4 = i2;
                }
                nif.q(z4);
                if (id4Var.j(i2) == 0) {
                    z5 = z;
                } else {
                    z5 = i2;
                }
                nif.q(z5);
                int b = okcVar2.b(id4Var.c());
                nif.q(!zArr4[b]);
                boolean z8 = z;
                this.f0++;
                zArr4[b] = z8;
                z7 |= id4Var.n().z;
                int i9 = i2;
                ac9 ac9Var = new ac9(this, b, id4Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && !z2 && ns7.m(id4Var.n().t)) {
                    int i10 = i9;
                    while (i10 < okcVar2.a) {
                        if (go2.f(okcVar2.a(i10).d[i9])) {
                            nif.q(!zArr4[i10]);
                            this.f0++;
                            zArr4[i10] = z8;
                            zArr3 = zArr4;
                            okcVar = okcVar2;
                            ?? hf7Var2 = new hf7(ac9Var, new ac9(this, i10, i9), id4Var.n());
                            arrayList.add(hf7Var2);
                            ac9Var = hf7Var2;
                            break;
                        }
                        i10++;
                        i9 = 0;
                    }
                }
                zArr3 = zArr4;
                okcVar = okcVar2;
                o9aVarArr[i8] = ac9Var;
                zArr2[i8] = z8;
                if (!z3) {
                    m9a m9aVar = this.P[b];
                    if (m9aVar.v() != 0 && !m9aVar.J(j2, z8)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3 = z6;
                }
            } else {
                zArr3 = zArr4;
                okcVar = okcVar2;
            }
            i8++;
            id4VarArr2 = id4VarArr;
            zArr4 = zArr3;
            okcVar2 = okcVar;
            i2 = 0;
            z = true;
        }
        if (this.d0 || !this.b0) {
            this.d0 = z7;
        }
        if (this.f0 == 0) {
            this.k0 = false;
            this.c0 = false;
            this.d0 = false;
            p97 p97Var = this.y;
            if (p97Var.c0()) {
                for (m9a m9aVar2 : this.P) {
                    m9aVar2.l();
                }
                p97Var.o();
            } else {
                boolean z9 = false;
                this.m0 = false;
                m9a[] m9aVarArr = this.P;
                int length2 = m9aVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    m9aVarArr[i11].G(z9);
                    i11++;
                    z9 = false;
                }
            }
        } else if (z3) {
            j2 = m(j2);
            for (int i12 = 0; i12 < o9aVarArr.length; i12++) {
                o9a o9aVar2 = o9aVarArr[i12];
                if (o9aVar2 != null) {
                    zArr2[i12] = true;
                    if (o9aVar2 instanceof hf7) {
                        hf7 hf7Var3 = (hf7) o9aVar2;
                        hf7Var3.e.clear();
                        hf7Var3.h = null;
                        hf7Var3.n = -9223372036854775807L;
                        hf7Var3.r = false;
                        hf7Var3.s = false;
                        hf7Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override
    public final boolean f() {
        boolean z;
        if (!this.m0 && this.y.c0()) {
            kv2 kv2Var = this.I;
            synchronized (kv2Var) {
                z = kv2Var.b;
            }
            if (z) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int g() {
        int i = 0;
        for (m9a m9aVar : this.P) {
            i += m9aVar.z();
        }
        return i;
    }

    @Override
    public final void h() {
        this.e0 = true;
    }

    @Override
    public final long i() {
        return v();
    }

    @Override
    public final long j(long j, tfa tfaVar) {
        b();
        if (!this.W.c()) {
            return 0L;
        }
        rfa f = this.W.f(j);
        return tfaVar.a(j, f.a.a, f.b.a);
    }

    public final long k(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.P.length; i++) {
            if (!z) {
                zpa zpaVar = this.V;
                zpaVar.getClass();
                if (!((boolean[]) zpaVar.d)[i]) {
                }
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    @Override
    public final void l() {
        int f = this.d.f(this.Z);
        p97 p97Var = this.y;
        IOException iOException = (IOException) p97Var.d;
        if (iOException == null) {
            mm6 mm6Var = (mm6) p97Var.c;
            if (mm6Var != null) {
                if (f == Integer.MIN_VALUE) {
                    f = mm6Var.a;
                }
                IOException iOException2 = mm6Var.e;
                if (iOException2 != null && mm6Var.f > f) {
                    throw iOException2;
                }
            }
            if (this.m0 && !this.S) {
                throw md8.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final long m(long j) {
        boolean z;
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hf7 hf7Var = (hf7) obj;
            hf7Var.e.clear();
            hf7Var.h = null;
            hf7Var.n = -9223372036854775807L;
            hf7Var.r = false;
            hf7Var.s = false;
            hf7Var.d.clear();
        }
        b();
        boolean[] zArr = (boolean[]) this.V.c;
        if (!this.W.c()) {
            j = 0;
        }
        this.c0 = false;
        if (this.i0 == j) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = j;
        if (p()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        p97 p97Var = this.y;
        if (b != 7 && (this.m0 || p97Var.c0())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                m9a m9aVar = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        m9aVar.I(m9aVar.q);
                    } else {
                        long r = m9aVar.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = m9aVar.q) == 0 && z) {
                            m9aVar.I(i);
                        } else if (m9aVar.J(j, this.m0)) {
                            continue;
                        } else if (!zArr[i3] && this.T) {
                        }
                    }
                }
            }
            return j;
        }
        this.k0 = false;
        this.j0 = j;
        this.m0 = false;
        this.d0 = false;
        if (p97Var.c0()) {
            for (m9a m9aVar2 : this.P) {
                m9aVar2.l();
            }
            p97Var.o();
            return j;
        }
        p97Var.d = null;
        for (m9a m9aVar3 : this.P) {
            m9aVar3.G(false);
        }
        return j;
    }

    @Override
    public final void n(long j) {
        if (!this.U) {
            b();
            if (!p()) {
                boolean[] zArr = (boolean[]) this.V.d;
                int length = this.P.length;
                for (int i = 0; i < length; i++) {
                    this.P[i].k(j, zArr[i]);
                }
            }
        }
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        zb9 zb9Var = (zb9) nm6Var;
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.d.getClass();
        this.e.p(im6Var, 1, -1, null, 0, null, zb9Var.s, this.X);
        if (!z) {
            for (m9a m9aVar : this.P) {
                m9aVar.G(false);
            }
            if (this.f0 > 0) {
                w57 w57Var = this.M;
                w57Var.getClass();
                w57Var.V(this);
            }
        }
    }

    public final boolean p() {
        if (this.j0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final long q() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        } else if (this.c0) {
            if (this.m0 || g() > this.l0) {
                this.c0 = false;
                return this.i0;
            }
            return -9223372036854775807L;
        } else {
            return -9223372036854775807L;
        }
    }

    public final void r() {
        long j;
        boolean z;
        boolean z2;
        es7 a;
        char c;
        if (!this.n0 && !this.S && this.R && this.W != null) {
            for (m9a m9aVar : this.P) {
                if (m9aVar.y() == null) {
                    return;
                }
            }
            this.I.d();
            int length = this.P.length;
            int i = -1;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                char c2 = 1;
                if (i2 >= length) {
                    break;
                }
                ew4 y = this.P[i2].y();
                y.getClass();
                int h = ns7.h(y.t);
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h != 4) {
                                c = 0;
                            } else {
                                c = 2;
                            }
                        } else {
                            c = 1;
                        }
                    } else {
                        c = 4;
                    }
                } else {
                    c = 3;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                c2 = 0;
                            } else {
                                c2 = 2;
                            }
                        }
                    } else {
                        c2 = 4;
                    }
                } else {
                    c2 = 3;
                }
                if (c > c2) {
                    i3 = i2;
                    i = h;
                }
                i2++;
            }
            nkc[] nkcVarArr = new nkc[length];
            boolean[] zArr = new boolean[length];
            int i4 = 0;
            while (true) {
                j = this.x;
                if (i4 >= length) {
                    break;
                }
                ew4 y2 = this.P[i4].y();
                y2.getClass();
                String str = y2.t;
                boolean i5 = ns7.i(str);
                if (!i5 && !ns7.m(str)) {
                    z = false;
                } else {
                    z = true;
                }
                zArr[i4] = z;
                this.T |= z;
                boolean k = ns7.k(str);
                if (j != -9223372036854775807L && length == 1 && k) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.U = z2;
                ww5 ww5Var = this.N;
                if (ww5Var != null) {
                    int i6 = ww5Var.a;
                    if (i5 || this.Q[i4].b) {
                        es7 es7Var = y2.m;
                        if (es7Var == null) {
                            a = new es7(ww5Var);
                        } else {
                            a = es7Var.a(ww5Var);
                        }
                        dw4 a2 = y2.a();
                        a2.l = a;
                        y2 = new ew4(a2);
                    }
                    if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                        dw4 a3 = y2.a();
                        a3.i = i6;
                        y2 = new ew4(a3);
                    }
                }
                int X0 = this.c.X0(y2);
                dw4 a4 = y2.a();
                a4.W = X0;
                ew4 ew4Var = new ew4(a4);
                if (i4 != i3) {
                    dw4 a5 = ew4Var.a();
                    a5.m = Integer.toString(i3);
                    ew4Var = new ew4(a5);
                }
                nkcVarArr[i4] = new nkc(Integer.toString(i4), ew4Var);
                this.P[i4].K(this.a0);
                i4++;
            }
            this.V = new zpa(new okc(nkcVarArr), zArr);
            if (this.U && this.X == -9223372036854775807L) {
                this.X = j;
                this.W = new xb9(this, this.W);
            }
            this.h.v(this.X, this.W, this.Y);
            this.S = true;
            w57 w57Var = this.M;
            w57Var.getClass();
            w57Var.r(this);
        }
    }

    @Override
    public final void s(w57 w57Var, long j) {
        this.M = w57Var;
        ew4 ew4Var = this.w;
        if (ew4Var != null) {
            I1(0, 3).g(ew4Var);
            B(new s06(-9223372036854775807L, new long[]{0}, new long[]{0}));
            E0();
            this.j0 = j;
            return;
        }
        this.I.e();
        C();
    }

    @Override
    public final okc t() {
        b();
        return (okc) this.V.b;
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        if (!this.m0) {
            p97 p97Var = this.y;
            if (!p97Var.Y() && !this.k0) {
                if ((!this.S && this.w == null) || this.f0 != 0) {
                    boolean e = this.I.e();
                    if (!p97Var.c0()) {
                        C();
                        return true;
                    }
                    return e;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final long v() {
        long j;
        boolean z;
        b();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (p()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                zpa zpaVar = this.V;
                if (((boolean[]) zpaVar.c)[i] && ((boolean[]) zpaVar.d)[i]) {
                    m9a m9aVar = this.P[i];
                    synchronized (m9aVar) {
                        z = m9aVar.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.P[i].s());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = k(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.i0;
        }
        return j;
    }

    @Override
    public final void w(long j) {
        boolean z;
        if (this.f0 > 0 && !p()) {
            boolean z2 = false;
            if (this.a0 != Long.MIN_VALUE) {
                b();
                boolean z3 = true;
                int i = 0;
                while (true) {
                    m9a[] m9aVarArr = this.P;
                    if (i >= m9aVarArr.length) {
                        break;
                    }
                    zpa zpaVar = this.V;
                    if (((boolean[]) zpaVar.d)[i] && (((boolean[]) zpaVar.c)[i] || !this.T)) {
                        m9a m9aVar = m9aVarArr[i];
                        synchronized (m9aVar) {
                            if (m9aVar.x != -1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        z3 &= z;
                    }
                    i++;
                }
                z2 = z3;
            }
            if (z2) {
                this.m0 = true;
            }
        }
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        long j3;
        zb9 zb9Var = (zb9) nm6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long k = k(true);
            if (k == Long.MIN_VALUE) {
                j3 = 0;
            } else {
                j3 = k + 10000;
            }
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        sjb sjbVar = zb9Var.c;
        hm6 hm6Var = new hm6(zb9Var.a, zb9Var.w, j);
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.d.getClass();
        this.e.r(im6Var, 1, -1, null, 0, null, zb9Var.s, this.X);
        this.m0 = true;
        w57 w57Var = this.M;
        w57Var.getClass();
        w57Var.V(this);
    }

    public final void y(int i) {
        b();
        zpa zpaVar = this.V;
        boolean[] zArr = (boolean[]) zpaVar.e;
        if (!zArr[i]) {
            ew4 ew4Var = ((okc) zpaVar.b).a(i).d[0];
            this.e.j(ns7.h(ew4Var.t), ew4Var, 0, null, this.i0);
            zArr[i] = true;
        }
    }

    public final void z(int i) {
        b();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.c)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (m9a m9aVar : this.P) {
                    m9aVar.G(false);
                }
                w57 w57Var = this.M;
                w57Var.getClass();
                w57Var.V(this);
            }
        }
    }
}
