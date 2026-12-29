package defpackage;

import android.content.Context;
import java.util.List;
public final class mgf implements zef {
    public final aff a;
    public final Object b = new Object();
    public final tlb c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final ngf h;

    public mgf(ngf ngfVar, Context context, yef yefVar, xn2 xn2Var, d8i d8iVar, List list, tlb tlbVar, long j, boolean z) {
        this.h = ngfVar;
        this.c = tlbVar;
        this.d = z;
        this.e = j;
        aff a = yefVar.a(context, xn2Var, this, cs3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(d8iVar);
    }

    @Override
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (cb4 e) {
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
    public final void d(hef hefVar) {
        this.c.accept(cb4.e(hefVar));
    }

    @Override
    public final void f(int i, int i2) {
        iqb iqbVar;
        try {
            iqbVar = this.h.f.a(i, i2);
        } catch (cb4 e) {
            this.c.accept(e);
            iqbVar = null;
        }
        this.a.p(iqbVar);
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
