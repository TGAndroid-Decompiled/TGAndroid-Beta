package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class qp7 implements za4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public bb4 F;
    public pp7[] G;
    public long[][] H;
    public int I;
    public final drb a;
    public final int b;
    public final boolean c;
    public final m88 d;
    public final m88 e;
    public final m88 f;
    public final m88 g;
    public final ArrayDeque h;
    public final caa i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public gk9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public m88 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public qp7(drb drbVar, int i) {
        boolean z;
        byte b;
        this.a = drbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        jv5 jv5Var = lv5.b;
        this.m = gk9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new caa();
        this.j = new ArrayList();
        this.g = new m88(16);
        this.h = new ArrayDeque();
        this.d = new m88(eud.a);
        this.e = new m88(6);
        this.f = new m88();
        this.s = -1;
        this.F = bb4.v;
        this.G = new pp7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.ab4 r44, defpackage.b31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp7.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        gk9 gk9Var;
        lza a = fwd.a(ab4Var, false);
        if (a != null) {
            gk9Var = lv5.u(a);
        } else {
            jv5 jv5Var = lv5.b;
            gk9Var = gk9.e;
        }
        this.m = gk9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        pp7[] pp7VarArr;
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
            caa caaVar = this.i;
            caaVar.a.clear();
            caaVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (pp7 pp7Var : this.G) {
            xec xecVar = pp7Var.b;
            int a = xecVar.a(j2);
            if (a == -1) {
                a = xecVar.b(j2);
            }
            pp7Var.g = a;
            gjc gjcVar = pp7Var.d;
            if (gjcVar != null) {
                gjcVar.b = false;
                gjcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(bb4 bb4Var) {
        if ((this.b & 16) == 0) {
            bb4Var = new sl4(bb4Var, this.a);
        }
        this.F = bb4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp7.g(long):void");
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
