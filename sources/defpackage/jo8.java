package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class jo8 implements dbf {
    public static final lc B = new lc((byte) 2);
    public int A;
    public final Context a;
    public final wp7 b;
    public final SparseArray c;
    public final boolean d;
    public final ah3 e;
    public final eo8 f;
    public final apb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final waf j;
    public ur k = new ur();
    public dt4 l;
    public final k4i m;
    public final oh9 n;
    public cpb o;
    public ebf p;
    public kaf q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public jo8(cq3 cq3Var) {
        long j;
        this.a = (Context) cq3Var.d;
        wp7 wp7Var = (wp7) cq3Var.f;
        wp7Var.getClass();
        this.b = wp7Var;
        this.c = new SparseArray();
        xr4 xr4Var = dv5.b;
        this.n = oh9.e;
        this.m = k4i.e;
        this.d = cq3Var.a;
        apb apbVar = (apb) cq3Var.g;
        this.g = apbVar;
        long j2 = cq3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        waf wafVar = (waf) cq3Var.h;
        this.j = wafVar;
        this.e = new ah3((vaf) cq3Var.e, wafVar, apbVar);
        this.f = new eo8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new dt4(new ct4());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override
    public final void a(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((go8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        ur urVar;
        if (this.v == 1) {
            this.u++;
            this.e.o(z);
            while (true) {
                int u = this.k.u();
                urVar = this.k;
                if (u <= 1) {
                    break;
                }
                urVar.m();
            }
            if (urVar.u() == 1) {
                io8 io8Var = (io8) this.k.m();
                io8Var.getClass();
                this.r = io8Var.a;
                this.s = io8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            cpb cpbVar = this.o;
            cpbVar.getClass();
            cpbVar.f(new hh8(this, (byte) 20));
        }
    }

    public final void c(Surface surface, int i, int i2) {
        ebf ebfVar = this.p;
        if (ebfVar == null) {
            return;
        }
        ah3 ah3Var = this.e;
        if (surface != null) {
            ebfVar.p(new aob(surface, i, i2, 0, false));
            ah3Var.f(surface, new vua(i, i2));
            return;
        }
        ebfVar.p(null);
        ah3Var.m();
    }

    @Override
    public final void d(laf lafVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new o28(go8Var, go8Var.h, lafVar, (byte) 18));
        }
    }

    public final void e() {
        dt4 dt4Var = this.l;
        long j = this.r;
        int i = this.s;
        xr4 xr4Var = dv5.b;
        this.e.v(i, j, dt4Var, oh9.e);
    }

    @Override
    public final void f(int i, int i2) {
        ct4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new dt4(a);
        e();
    }

    @Override
    public final void h(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                go8 go8Var = (go8) it.next();
                go8Var.i.execute(new fo8(go8Var.h, (byte) 0));
            }
            if (z) {
                kaf kafVar = this.q;
                if (kafVar != null) {
                    kafVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            io8 io8Var = (io8) this.k.n(j);
            if (io8Var != null) {
                this.r = io8Var.a;
                this.s = io8Var.b;
                e();
            }
            eo8 eo8Var = this.f;
            ah3 ah3Var = this.e;
            ah3Var.g(j, eo8Var);
            long j2 = this.x;
            if (j2 != -9223372036854775807L && j >= j2) {
                ah3Var.b();
                this.y = true;
            }
        }
    }

    @Override
    public final void k(float f) {
        ct4 a = this.l.a();
        a.a(f);
        this.l = new dt4(a);
        e();
    }
}
