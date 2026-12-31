package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class jl7 implements w94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public y94 F;
    public il7[] G;
    public long[][] H;
    public int I;
    public final shb a;
    public final int b;
    public final boolean c;
    public final h48 d;
    public final h48 e;
    public final h48 f;
    public final h48 g;
    public final ArrayDeque h;
    public final h3a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public wd9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public h48 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public jl7(shb shbVar, int i) {
        boolean z;
        byte b;
        this.a = shbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        mp4 mp4Var = vr5.b;
        this.m = wd9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new h3a();
        this.j = new ArrayList();
        this.g = new h48(16);
        this.h = new ArrayDeque();
        this.d = new h48(jpg.a);
        this.e = new h48(6);
        this.f = new h48();
        this.s = -1;
        this.F = y94.v;
        this.G = new il7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.x94 r44, defpackage.d31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl7.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        wd9 wd9Var;
        zqa a = arg.a(x94Var, false);
        if (a != null) {
            wd9Var = vr5.u(a);
        } else {
            mp4 mp4Var = vr5.b;
            wd9Var = wd9.e;
        }
        this.m = wd9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        il7[] il7VarArr;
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
            h3a h3aVar = this.i;
            h3aVar.a.clear();
            h3aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (il7 il7Var : this.G) {
            n8f n8fVar = il7Var.b;
            int a = n8fVar.a(j2);
            if (a == -1) {
                a = n8fVar.b(j2);
            }
            il7Var.g = a;
            hdf hdfVar = il7Var.d;
            if (hdfVar != null) {
                hdfVar.b = false;
                hdfVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(y94 y94Var) {
        if ((this.b & 16) == 0) {
            y94Var = new gk4(y94Var, this.a);
        }
        this.F = y94Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl7.g(long):void");
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
