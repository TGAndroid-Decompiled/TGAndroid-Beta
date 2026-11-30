package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class ij7 implements n84 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public p84 F;
    public hj7[] G;
    public long[][] H;
    public int I;
    public final ghb a;
    public final int b;
    public final boolean c;
    public final b08 d;
    public final b08 e;
    public final b08 f;
    public final b08 g;
    public final ArrayDeque h;
    public final r1a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public rb9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public b08 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ij7(ghb ghbVar, int i) {
        boolean z;
        byte b;
        this.a = ghbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        mp5 mp5Var = op5.b;
        this.m = rb9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new r1a();
        this.j = new ArrayList();
        this.g = new b08(16);
        this.h = new ArrayDeque();
        this.d = new b08(oid.a);
        this.e = new b08(6);
        this.f = new b08();
        this.s = -1;
        this.F = p84.v;
        this.G = new hj7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.o84 r44, defpackage.w11 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij7.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        rb9 rb9Var;
        hqa a = nkd.a(o84Var, false);
        if (a != null) {
            rb9Var = op5.u(a);
        } else {
            mp5 mp5Var = op5.b;
            rb9Var = rb9.e;
        }
        this.m = rb9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        hj7[] hj7VarArr;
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
            r1a r1aVar = this.i;
            r1aVar.a.clear();
            r1aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (hj7 hj7Var : this.G) {
            p4c p4cVar = hj7Var.b;
            int a = p4cVar.a(j2);
            if (a == -1) {
                a = p4cVar.b(j2);
            }
            hj7Var.g = a;
            w8c w8cVar = hj7Var.d;
            if (w8cVar != null) {
                w8cVar.b = false;
                w8cVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(p84 p84Var) {
        if ((this.b & 16) == 0) {
            p84Var = new si4(p84Var, this.a);
        }
        this.F = p84Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij7.g(long):void");
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
