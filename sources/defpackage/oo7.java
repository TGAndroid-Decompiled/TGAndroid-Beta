package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class oo7 implements cb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public eb4 F;
    public no7[] G;
    public long[][] H;
    public int I;
    public final wob a;
    public final int b;
    public final boolean c;
    public final v68 d;
    public final v68 e;
    public final v68 f;
    public final v68 g;
    public final ArrayDeque h;
    public final h8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public li9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public v68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public oo7(wob wobVar, int i) {
        boolean z;
        byte b;
        this.a = wobVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        zu5 zu5Var = bv5.b;
        this.m = li9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new h8a();
        this.j = new ArrayList();
        this.g = new v68(16);
        this.h = new ArrayDeque();
        this.d = new v68(xqd.a);
        this.e = new v68(6);
        this.f = new v68();
        this.s = -1;
        this.F = eb4.v;
        this.G = new no7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.db4 r44, defpackage.e31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo7.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        li9 li9Var;
        nxa a = xsd.a(db4Var, false);
        if (a != null) {
            li9Var = bv5.u(a);
        } else {
            zu5 zu5Var = bv5.b;
            li9Var = li9.e;
        }
        this.m = li9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        no7[] no7VarArr;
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
            h8a h8aVar = this.i;
            h8aVar.a.clear();
            h8aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (no7 no7Var : this.G) {
            icc iccVar = no7Var.b;
            int a = iccVar.a(j2);
            if (a == -1) {
                a = iccVar.b(j2);
            }
            no7Var.g = a;
            rgc rgcVar = no7Var.d;
            if (rgcVar != null) {
                rgcVar.b = false;
                rgcVar.c = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo7.g(long):void");
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
