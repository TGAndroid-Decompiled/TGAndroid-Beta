package defpackage;

import android.content.Context;
import java.util.List;
public final class o0d implements czc {
    public final dzc a;
    public final Object b = new Object();
    public final t6c c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final p0d h;

    public o0d(p0d p0dVar, Context context, bzc bzcVar, rp2 rp2Var, jsf jsfVar, List list, t6c t6cVar, long j, boolean z) {
        this.h = p0dVar;
        this.c = t6cVar;
        this.d = z;
        this.e = j;
        dzc a = bzcVar.a(context, rp2Var, this, bu3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(jsfVar);
    }

    @Override
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (td4 e) {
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
    public final void c(kyc kycVar) {
        this.c.accept(td4.e(kycVar));
    }

    @Override
    public final void g(int i, int i2) {
        dyb dybVar;
        try {
            dybVar = this.h.f.a(i, i2);
        } catch (td4 e) {
            this.c.accept(e);
            dybVar = null;
        }
        this.a.p(dybVar);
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
