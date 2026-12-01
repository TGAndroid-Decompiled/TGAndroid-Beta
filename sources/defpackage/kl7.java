package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class kl7 implements k94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public m94 F;
    public jl7[] G;
    public long[][] H;
    public int I;
    public final pjb a;
    public final int b;
    public final boolean c;
    public final j28 d;
    public final j28 e;
    public final j28 f;
    public final j28 g;
    public final ArrayDeque h;
    public final x3a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public zd9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public j28 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public kl7(pjb pjbVar, int i) {
        boolean z;
        byte b;
        this.a = pjbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        mr5 mr5Var = or5.b;
        this.m = zd9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new x3a();
        this.j = new ArrayList();
        this.g = new j28(16);
        this.h = new ArrayDeque();
        this.d = new j28(hld.a);
        this.e = new j28(6);
        this.f = new j28();
        this.s = -1;
        this.F = m94.v;
        this.G = new jl7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.l94 r44, defpackage.h21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl7.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        zd9 zd9Var;
        qsa a = ind.a(l94Var, false);
        if (a != null) {
            zd9Var = or5.u(a);
        } else {
            mr5 mr5Var = or5.b;
            zd9Var = zd9.e;
        }
        this.m = zd9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        jl7[] jl7VarArr;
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
            x3a x3aVar = this.i;
            x3aVar.a.clear();
            x3aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (jl7 jl7Var : this.G) {
            y6c y6cVar = jl7Var.b;
            int a = y6cVar.a(j2);
            if (a == -1) {
                a = y6cVar.b(j2);
            }
            jl7Var.g = a;
            fbc fbcVar = jl7Var.d;
            if (fbcVar != null) {
                fbcVar.b = false;
                fbcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(m94 m94Var) {
        if ((this.b & 16) == 0) {
            m94Var = new wj4(m94Var, this.a);
        }
        this.F = m94Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl7.g(long):void");
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
