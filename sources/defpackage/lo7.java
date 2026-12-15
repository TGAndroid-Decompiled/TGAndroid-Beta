package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class lo7 implements bb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public db4 F;
    public ko7[] G;
    public long[][] H;
    public int I;
    public final rob a;
    public final int b;
    public final boolean c;
    public final s68 d;
    public final s68 e;
    public final s68 f;
    public final s68 g;
    public final ArrayDeque h;
    public final e8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ii9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public s68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public lo7(rob robVar, int i) {
        boolean z;
        byte b;
        this.a = robVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        wu5 wu5Var = yu5.b;
        this.m = ii9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new e8a();
        this.j = new ArrayList();
        this.g = new s68(16);
        this.h = new ArrayDeque();
        this.d = new s68(tqd.a);
        this.e = new s68(6);
        this.f = new s68();
        this.s = -1;
        this.F = db4.v;
        this.G = new ko7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.cb4 r44, defpackage.e31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo7.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        ii9 ii9Var;
        kxa a = tsd.a(cb4Var, false);
        if (a != null) {
            ii9Var = yu5.u(a);
        } else {
            wu5 wu5Var = yu5.b;
            ii9Var = ii9.e;
        }
        this.m = ii9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        ko7[] ko7VarArr;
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
            e8a e8aVar = this.i;
            e8aVar.a.clear();
            e8aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (ko7 ko7Var : this.G) {
            ecc eccVar = ko7Var.b;
            int a = eccVar.a(j2);
            if (a == -1) {
                a = eccVar.b(j2);
            }
            ko7Var.g = a;
            ngc ngcVar = ko7Var.d;
            if (ngcVar != null) {
                ngcVar.b = false;
                ngcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(db4 db4Var) {
        if ((this.b & 16) == 0) {
            db4Var = new vl4(db4Var, this.a);
        }
        this.F = db4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo7.g(long):void");
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
