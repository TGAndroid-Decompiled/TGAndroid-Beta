package defpackage;

import android.content.Context;
import java.util.List;
public final class eme implements ske {
    public final tke a;
    public final Object b = new Object();
    public final ryb c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final fme h;

    public eme(fme fmeVar, Context context, rke rkeVar, lq2 lq2Var, ceh cehVar, List list, ryb rybVar, long j, boolean z) {
        this.h = fmeVar;
        this.c = rybVar;
        this.d = z;
        this.e = j;
        tke a = rkeVar.a(context, lq2Var, this, cv3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(cehVar);
    }

    @Override
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (qe4 e) {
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
    public final void c(ake akeVar) {
        this.c.accept(qe4.e(akeVar));
    }

    @Override
    public final void i(int i, int i2) {
        yzb yzbVar;
        try {
            yzbVar = this.h.f.a(i, i2);
        } catch (qe4 e) {
            this.c.accept(e);
            yzbVar = null;
        }
        this.a.p(yzbVar);
    }

    @Override
    public final void j(long j, boolean z) {
        if (!this.d) {
            synchronized (this.b) {
                this.g++;
            }
            b();
        }
    }

    @Override
    public final void l(float f) {
    }
}
