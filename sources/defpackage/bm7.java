package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class bm7 implements fa4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public ha4 F;
    public am7[] G;
    public long[][] H;
    public int I;
    public final mkb a;
    public final int b;
    public final boolean c;
    public final d38 d;
    public final d38 e;
    public final d38 f;
    public final d38 g;
    public final ArrayDeque h;
    public final r4a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public te9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public d38 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public bm7(mkb mkbVar, int i) {
        boolean z;
        byte b;
        this.a = mkbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        hs5 hs5Var = js5.b;
        this.m = te9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new r4a();
        this.j = new ArrayList();
        this.g = new d38(16);
        this.h = new ArrayDeque();
        this.d = new d38(lmd.a);
        this.e = new d38(6);
        this.f = new d38();
        this.s = -1;
        this.F = ha4.v;
        this.G = new am7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.ga4 r44, defpackage.t21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm7.b(ga4, t21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        te9 te9Var;
        nta a = mod.a(ga4Var, false);
        if (a != null) {
            te9Var = js5.u(a);
        } else {
            hs5 hs5Var = js5.b;
            te9Var = te9.e;
        }
        this.m = te9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        am7[] am7VarArr;
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = (byte) 0;
                this.q = 0;
                return;
            }
            r4a r4aVar = this.i;
            r4aVar.a.clear();
            r4aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (am7 am7Var : this.G) {
            w7c w7cVar = am7Var.b;
            int a = w7cVar.a(j2);
            if (a == -1) {
                a = w7cVar.b(j2);
            }
            am7Var.g = a;
            ecc eccVar = am7Var.d;
            if (eccVar != null) {
                eccVar.b = false;
                eccVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(ha4 ha4Var) {
        if ((this.b & 16) == 0) {
            ha4Var = new qk4(ha4Var, this.a);
        }
        this.F = ha4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm7.g(long):void");
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
