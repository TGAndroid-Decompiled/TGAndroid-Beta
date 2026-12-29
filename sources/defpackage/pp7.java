package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class pp7 implements xb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public zb4 F;
    public op7[] G;
    public long[][] H;
    public int I;
    public final dpb a;
    public final int b;
    public final boolean c;
    public final r88 d;
    public final r88 e;
    public final r88 f;
    public final r88 g;
    public final ArrayDeque h;
    public final i9a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public gj9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public r88 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public pp7(dpb dpbVar, int i) {
        boolean z;
        byte b;
        this.a = dpbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        yr4 yr4Var = fv5.b;
        this.m = gj9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new i9a();
        this.j = new ArrayList();
        this.g = new r88(16);
        this.h = new ArrayDeque();
        this.d = new r88(thg.a);
        this.e = new r88(6);
        this.f = new r88();
        this.s = -1;
        this.F = zb4.v;
        this.G = new op7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.yb4 r44, defpackage.p31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp7.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        gj9 gj9Var;
        rxa a = ejg.a(yb4Var, false);
        if (a != null) {
            gj9Var = fv5.u(a);
        } else {
            yr4 yr4Var = fv5.b;
            gj9Var = gj9.e;
        }
        this.m = gj9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        op7[] op7VarArr;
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
            i9a i9aVar = this.i;
            i9aVar.a.clear();
            i9aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (op7 op7Var : this.G) {
            f0f f0fVar = op7Var.b;
            int a = f0fVar.a(j2);
            if (a == -1) {
                a = f0fVar.b(j2);
            }
            op7Var.g = a;
            b5f b5fVar = op7Var.d;
            if (b5fVar != null) {
                b5fVar.b = false;
                b5fVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(zb4 zb4Var) {
        if ((this.b & 16) == 0) {
            zb4Var = new tm4(zb4Var, this.a);
        }
        this.F = zb4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp7.g(long):void");
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
