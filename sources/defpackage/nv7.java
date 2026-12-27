package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class nv7 implements mf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public of4 F;
    public mv7[] G;
    public long[][] H;
    public int I;
    public final syb a;
    public final int b;
    public final boolean c;
    public final te8 d;
    public final te8 e;
    public final te8 f;
    public final te8 g;
    public final ArrayDeque h;
    public final hha i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public tq9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public te8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public nv7(syb sybVar, int i) {
        boolean z;
        byte b;
        this.a = sybVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        vv4 vv4Var = t06.b;
        this.m = tq9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new hha();
        this.j = new ArrayList();
        this.g = new te8(16);
        this.h = new ArrayDeque();
        this.d = new te8(rnf.a);
        this.e = new te8(6);
        this.f = new te8();
        this.s = -1;
        this.F = of4.v;
        this.G = new mv7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.nf4 r44, defpackage.q41 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv7.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        tq9 tq9Var;
        y6b a = epf.a(nf4Var, false);
        if (a != null) {
            tq9Var = t06.u(a);
        } else {
            vv4 vv4Var = t06.b;
            tq9Var = tq9.e;
        }
        this.m = tq9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        mv7[] mv7VarArr;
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
            hha hhaVar = this.i;
            hhaVar.a.clear();
            hhaVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (mv7 mv7Var : this.G) {
            a6e a6eVar = mv7Var.b;
            int a = a6eVar.a(j2);
            if (a == -1) {
                a = a6eVar.b(j2);
            }
            mv7Var.g = a;
            qae qaeVar = mv7Var.d;
            if (qaeVar != null) {
                qaeVar.b = false;
                qaeVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(of4 of4Var) {
        if ((this.b & 16) == 0) {
            of4Var = new mq4(of4Var, this.a);
        }
        this.F = of4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv7.g(long):void");
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
