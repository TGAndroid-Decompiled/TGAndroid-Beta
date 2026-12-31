package defpackage;

import android.content.Context;
import java.util.List;
public final class oof implements cnf {
    public final dnf a;
    public final Object b = new Object();
    public final i9b c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final pof h;

    public oof(pof pofVar, Context context, bnf bnfVar, jm2 jm2Var, rfi rfiVar, List list, i9b i9bVar, long j, boolean z) {
        this.h = pofVar;
        this.c = i9bVar;
        this.d = z;
        this.e = j;
        dnf a = bnfVar.a(context, jm2Var, this, mq3.a, j, z);
        this.a = a;
        a.i(list);
        a.n(rfiVar);
    }

    @Override
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (b94 e) {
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
            this.a.l(-3L);
        }
    }

    @Override
    public final void d(kmf kmfVar) {
        this.c.accept(b94.e(kmfVar));
    }

    @Override
    public final void g(int i, int i2) {
        xib xibVar;
        try {
            xibVar = this.h.f.a(i, i2);
        } catch (b94 e) {
            this.c.accept(e);
            xibVar = null;
        }
        this.a.q(xibVar);
    }

    @Override
    public final void h(long j, boolean z) {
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
