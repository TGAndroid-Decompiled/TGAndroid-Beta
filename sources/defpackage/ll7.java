package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class ll7 implements k94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public m94 F;
    public kl7[] G;
    public long[][] H;
    public int I;
    public final tjb a;
    public final int b;
    public final boolean c;
    public final n28 d;
    public final n28 e;
    public final n28 f;
    public final n28 g;
    public final ArrayDeque h;
    public final b4a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public de9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public n28 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ll7(tjb tjbVar, int i) {
        boolean z;
        byte b;
        this.a = tjbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        mr5 mr5Var = or5.b;
        this.m = de9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new b4a();
        this.j = new ArrayList();
        this.g = new n28(16);
        this.h = new ArrayDeque();
        this.d = new n28(lld.a);
        this.e = new n28(6);
        this.f = new n28();
        this.s = -1;
        this.F = m94.v;
        this.G = new kl7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.l94 r44, defpackage.h21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll7.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        de9 de9Var;
        usa a = mnd.a(l94Var, false);
        if (a != null) {
            de9Var = or5.u(a);
        } else {
            mr5 mr5Var = or5.b;
            de9Var = de9.e;
        }
        this.m = de9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        kl7[] kl7VarArr;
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
            b4a b4aVar = this.i;
            b4aVar.a.clear();
            b4aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (kl7 kl7Var : this.G) {
            d7c d7cVar = kl7Var.b;
            int a = d7cVar.a(j2);
            if (a == -1) {
                a = d7cVar.b(j2);
            }
            kl7Var.g = a;
            lbc lbcVar = kl7Var.d;
            if (lbcVar != null) {
                lbcVar.b = false;
                lbcVar.c = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll7.g(long):void");
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
