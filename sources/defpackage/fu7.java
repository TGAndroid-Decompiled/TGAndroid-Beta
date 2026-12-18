package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class fu7 implements pe4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public re4 F;
    public eu7[] G;
    public long[][] H;
    public int I;
    public final wwb a;
    public final int b;
    public final boolean c;
    public final jd8 d;
    public final jd8 e;
    public final jd8 f;
    public final jd8 g;
    public final ArrayDeque h;
    public final zfa i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public hp9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public jd8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public fu7(wwb wwbVar, int i) {
        boolean z;
        byte b;
        this.a = wwbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        xu4 xu4Var = uz5.b;
        this.m = hp9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new zfa();
        this.j = new ArrayList();
        this.g = new jd8(16);
        this.h = new ArrayDeque();
        this.d = new jd8(h1e.c);
        this.e = new jd8(6);
        this.f = new jd8();
        this.s = -1;
        this.F = re4.v;
        this.G = new eu7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.qe4 r44, defpackage.w31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu7.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        hp9 hp9Var;
        j5b a = h3e.a(qe4Var, false);
        if (a != null) {
            hp9Var = uz5.u(a);
        } else {
            xu4 xu4Var = uz5.b;
            hp9Var = hp9.e;
        }
        this.m = hp9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        eu7[] eu7VarArr;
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
            zfa zfaVar = this.i;
            zfaVar.a.clear();
            zfaVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (eu7 eu7Var : this.G) {
            skc skcVar = eu7Var.b;
            int a = skcVar.a(j2);
            if (a == -1) {
                a = skcVar.b(j2);
            }
            eu7Var.g = a;
            hpc hpcVar = eu7Var.d;
            if (hpcVar != null) {
                hpcVar.b = false;
                hpcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(re4 re4Var) {
        if ((this.b & 16) == 0) {
            re4Var = new pp4(re4Var, this.a);
        }
        this.F = re4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu7.g(long):void");
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
