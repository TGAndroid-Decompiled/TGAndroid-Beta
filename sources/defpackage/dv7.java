package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class dv7 implements rf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public tf4 F;
    public cv7[] G;
    public long[][] H;
    public int I;
    public final sxb a;
    public final int b;
    public final boolean c;
    public final yd8 d;
    public final yd8 e;
    public final yd8 f;
    public final yd8 g;
    public final ArrayDeque h;
    public final pga i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public zp9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public yd8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public dv7(sxb sxbVar, int i) {
        boolean z;
        byte b;
        this.a = sxbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        zv4 zv4Var = x06.b;
        this.m = zp9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new pga();
        this.j = new ArrayList();
        this.g = new yd8(16);
        this.h = new ArrayDeque();
        this.d = new yd8(b3e.a);
        this.e = new yd8(6);
        this.f = new yd8();
        this.s = -1;
        this.F = tf4.v;
        this.G = new cv7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.sf4 r44, defpackage.u41 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv7.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        zp9 zp9Var;
        g6b a = o4e.a(sf4Var, false);
        if (a != null) {
            zp9Var = x06.u(a);
        } else {
            zv4 zv4Var = x06.b;
            zp9Var = zp9.e;
        }
        this.m = zp9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        cv7[] cv7VarArr;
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
            pga pgaVar = this.i;
            pgaVar.a.clear();
            pgaVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (cv7 cv7Var : this.G) {
            mlc mlcVar = cv7Var.b;
            int a = mlcVar.a(j2);
            if (a == -1) {
                a = mlcVar.b(j2);
            }
            cv7Var.g = a;
            dqc dqcVar = cv7Var.d;
            if (dqcVar != null) {
                dqcVar.b = false;
                dqcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(tf4 tf4Var) {
        if ((this.b & 16) == 0) {
            tf4Var = new tq4(tf4Var, this.a);
        }
        this.F = tf4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv7.g(long):void");
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
