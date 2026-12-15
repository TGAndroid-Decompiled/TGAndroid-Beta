package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class mo7 implements cb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public eb4 F;
    public lo7[] G;
    public long[][] H;
    public int I;
    public final uob a;
    public final int b;
    public final boolean c;
    public final t68 d;
    public final t68 e;
    public final t68 f;
    public final t68 g;
    public final ArrayDeque h;
    public final f8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ji9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public t68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public mo7(uob uobVar, int i) {
        boolean z;
        byte b;
        this.a = uobVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        xu5 xu5Var = zu5.b;
        this.m = ji9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new f8a();
        this.j = new ArrayList();
        this.g = new t68(16);
        this.h = new ArrayDeque();
        this.d = new t68(vqd.a);
        this.e = new t68(6);
        this.f = new t68();
        this.s = -1;
        this.F = eb4.v;
        this.G = new lo7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.db4 r44, defpackage.e31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo7.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        ji9 ji9Var;
        lxa a = vsd.a(db4Var, false);
        if (a != null) {
            ji9Var = zu5.u(a);
        } else {
            xu5 xu5Var = zu5.b;
            ji9Var = ji9.e;
        }
        this.m = ji9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        lo7[] lo7VarArr;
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
            f8a f8aVar = this.i;
            f8aVar.a.clear();
            f8aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (lo7 lo7Var : this.G) {
            gcc gccVar = lo7Var.b;
            int a = gccVar.a(j2);
            if (a == -1) {
                a = gccVar.b(j2);
            }
            lo7Var.g = a;
            pgc pgcVar = lo7Var.d;
            if (pgcVar != null) {
                pgcVar.b = false;
                pgcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(eb4 eb4Var) {
        if ((this.b & 16) == 0) {
            eb4Var = new wl4(eb4Var, this.a);
        }
        this.F = eb4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo7.g(long):void");
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
