package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class ko7 implements wb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public yb4 F;
    public jo7[] G;
    public long[][] H;
    public int I;
    public final vmb a;
    public final int b;
    public final boolean c;
    public final z68 d;
    public final z68 e;
    public final z68 f;
    public final z68 g;
    public final ArrayDeque h;
    public final n7a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public oh9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public z68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ko7(vmb vmbVar, int i) {
        boolean z;
        byte b;
        this.a = vmbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        xr4 xr4Var = dv5.b;
        this.m = oh9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new n7a();
        this.j = new ArrayList();
        this.g = new z68(16);
        this.h = new ArrayDeque();
        this.d = new z68(aeg.a);
        this.e = new z68(6);
        this.f = new z68();
        this.s = -1;
        this.F = yb4.v;
        this.G = new jo7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.xb4 r44, defpackage.o31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko7.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        oh9 oh9Var;
        wva a = pfg.a(xb4Var, false);
        if (a != null) {
            oh9Var = dv5.u(a);
        } else {
            xr4 xr4Var = dv5.b;
            oh9Var = oh9.e;
        }
        this.m = oh9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        jo7[] jo7VarArr;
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
            n7a n7aVar = this.i;
            n7aVar.a.clear();
            n7aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (jo7 jo7Var : this.G) {
            bxe bxeVar = jo7Var.b;
            int a = bxeVar.a(j2);
            if (a == -1) {
                a = bxeVar.b(j2);
            }
            jo7Var.g = a;
            j1f j1fVar = jo7Var.d;
            if (j1fVar != null) {
                j1fVar.b = false;
                j1fVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(yb4 yb4Var) {
        if ((this.b & 16) == 0) {
            yb4Var = new sm4(yb4Var, this.a);
        }
        this.F = yb4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko7.g(long):void");
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
