package defpackage;

import android.content.Context;
import java.util.List;
public final class n1d implements b0d {
    public final c0d a;
    public final Object b = new Object();
    public final p0c c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final o1d h;

    public n1d(o1d o1dVar, Context context, a0d a0dVar, rq2 rq2Var, ntf ntfVar, List list, p0c p0cVar, long j, boolean z) {
        this.h = o1dVar;
        this.c = p0cVar;
        this.d = z;
        this.e = j;
        c0d a = a0dVar.a(context, rq2Var, this, gv3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(ntfVar);
    }

    @Override
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (ve4 e) {
            this.c.accept(e);
        }
    }

    public final void b() {
        boolean z;
        int i;
        synchronized (this.b) {
            int i2 = this.g;
            if (i2 > 0 && (i = this.f) < -1) {
                z = true;
                this.f = i + 1;
                this.g = i2 - 1;
            } else {
                z = false;
            }
        }
        if (z) {
            this.a.k(-3L);
        }
    }

    @Override
    public final void c(jzc jzcVar) {
        this.c.accept(ve4.e(jzcVar));
    }

    @Override
    public final void g(int i, int i2) {
        yyb yybVar;
        try {
            yybVar = this.h.f.a(i, i2);
        } catch (ve4 e) {
            this.c.accept(e);
            yybVar = null;
        }
        this.a.p(yybVar);
    }

    @Override
    public final void i(long j, boolean z) {
        if (!this.d) {
            synchronized (this.b) {
                this.g++;
            }
            b();
        }
    }

    @Override
    public final void k(float f) {
    }
}
