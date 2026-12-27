package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class tw8 implements ske {
    public static final oc B = new oc((byte) 2);
    public int A;
    public final Context a;
    public final ax7 b;
    public final SparseArray c;
    public final boolean d;
    public final vj3 e;
    public final ow8 f;
    public final y0c g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final lke j;
    public hs k = new hs();
    public cx4 l;
    public final ceh m;
    public final tq9 n;
    public a1c o;
    public tke p;
    public zje q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public tw8(dt3 dt3Var) {
        long j;
        this.a = (Context) dt3Var.d;
        ax7 ax7Var = (ax7) dt3Var.f;
        ax7Var.getClass();
        this.b = ax7Var;
        this.c = new SparseArray();
        vv4 vv4Var = t06.b;
        this.n = tq9.e;
        this.m = ceh.e;
        this.d = dt3Var.a;
        y0c y0cVar = (y0c) dt3Var.g;
        this.g = y0cVar;
        long j2 = dt3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        lke lkeVar = (lke) dt3Var.h;
        this.j = lkeVar;
        this.e = new vj3((kke) dt3Var.e, lkeVar, y0cVar);
        this.f = new ow8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new cx4(new bx4());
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
            ((qw8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        hs hsVar;
        if (this.v == 1) {
            this.u++;
            this.e.o(z);
            while (true) {
                int u = this.k.u();
                hsVar = this.k;
                if (u <= 1) {
                    break;
                }
                hsVar.m();
            }
            if (hsVar.u() == 1) {
                sw8 sw8Var = (sw8) this.k.m();
                sw8Var.getClass();
                this.r = sw8Var.a;
                this.s = sw8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            a1c a1cVar = this.o;
            a1cVar.getClass();
            a1cVar.f(new vp8(this, (byte) 18));
        }
    }

    @Override
    public final void c(ake akeVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            qw8 qw8Var = (qw8) it.next();
            qw8Var.i.execute(new m98(qw8Var, qw8Var.h, akeVar, (byte) 19));
        }
    }

    public final void d(Surface surface, int i, int i2) {
        tke tkeVar = this.p;
        if (tkeVar == null) {
            return;
        }
        vj3 vj3Var = this.e;
        if (surface != null) {
            tkeVar.p(new yzb(surface, i, i2, 0, false));
            vj3Var.f(surface, new w5b(i, i2));
            return;
        }
        tkeVar.p(null);
        vj3Var.m();
    }

    public final void e() {
        cx4 cx4Var = this.l;
        long j = this.r;
        int i = this.s;
        vv4 vv4Var = t06.b;
        this.e.v(i, j, cx4Var, tq9.e);
    }

    @Override
    public final void i(int i, int i2) {
        bx4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new cx4(a);
        e();
    }

    @Override
    public final void j(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                qw8 qw8Var = (qw8) it.next();
                qw8Var.i.execute(new pw8(qw8Var.h, (byte) 0));
            }
            if (z) {
                zje zjeVar = this.q;
                if (zjeVar != null) {
                    zjeVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            sw8 sw8Var = (sw8) this.k.n(j);
            if (sw8Var != null) {
                this.r = sw8Var.a;
                this.s = sw8Var.b;
                e();
            }
            ow8 ow8Var = this.f;
            vj3 vj3Var = this.e;
            vj3Var.g(j, ow8Var);
            long j2 = this.x;
            if (j2 != -9223372036854775807L && j >= j2) {
                vj3Var.b();
                this.y = true;
            }
        }
    }

    @Override
    public final void l(float f) {
        bx4 a = this.l.a();
        a.a(f);
        this.l = new cx4(a);
        e();
    }
}
