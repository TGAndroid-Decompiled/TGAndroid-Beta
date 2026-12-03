package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class am7 implements ea4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public ga4 F;
    public zl7[] G;
    public long[][] H;
    public int I;
    public final lkb a;
    public final int b;
    public final boolean c;
    public final c38 d;
    public final c38 e;
    public final c38 f;
    public final c38 g;
    public final ArrayDeque h;
    public final q4a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public se9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public c38 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public am7(lkb lkbVar, int i) {
        boolean z;
        byte b;
        this.a = lkbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        gs5 gs5Var = is5.b;
        this.m = se9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new q4a();
        this.j = new ArrayList();
        this.g = new c38(16);
        this.h = new ArrayDeque();
        this.d = new c38(kmd.a);
        this.e = new c38(6);
        this.f = new c38();
        this.s = -1;
        this.F = ga4.v;
        this.G = new zl7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.fa4 r44, defpackage.t21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am7.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        se9 se9Var;
        mta a = lod.a(fa4Var, false);
        if (a != null) {
            se9Var = is5.u(a);
        } else {
            gs5 gs5Var = is5.b;
            se9Var = se9.e;
        }
        this.m = se9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        zl7[] zl7VarArr;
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
            q4a q4aVar = this.i;
            q4aVar.a.clear();
            q4aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (zl7 zl7Var : this.G) {
            v7c v7cVar = zl7Var.b;
            int a = v7cVar.a(j2);
            if (a == -1) {
                a = v7cVar.b(j2);
            }
            zl7Var.g = a;
            dcc dccVar = zl7Var.d;
            if (dccVar != null) {
                dccVar.b = false;
                dccVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if ((this.b & 16) == 0) {
            ga4Var = new pk4(ga4Var, this.a);
        }
        this.F = ga4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am7.g(long):void");
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
