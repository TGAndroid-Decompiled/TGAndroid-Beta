package defpackage;
public final class bs3 extends ds3 implements k03, nz2 {
    public static final long n = cy.a.objectFieldOffset(bs3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final d03 d;
    public final oz2 e;
    public Object f;
    public final Object h;

    public bs3(d03 d03Var, oz2 oz2Var) {
        super(-1);
        this.d = d03Var;
        this.e = oz2Var;
        this.f = k88.a;
        this.h = qwd.b(oz2Var.getContext());
    }

    @Override
    public final k03 getCallerFrame() {
        return this.e;
    }

    @Override
    public final a03 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = k88.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object hs2Var;
        Throwable a = bp9.a(obj);
        if (a == null) {
            hs2Var = obj;
        } else {
            hs2Var = new hs2(a, false);
        }
        oz2 oz2Var = this.e;
        a03 context = oz2Var.getContext();
        d03 d03Var = this.d;
        if (d03Var.e(context)) {
            this.f = hs2Var;
            this.c = 0;
            d03Var.d(oz2Var.getContext(), this);
            return;
        }
        v74 a2 = y3c.a();
        if (a2.c >= 4294967296L) {
            this.f = hs2Var;
            this.c = 0;
            kt ktVar = a2.e;
            if (ktVar == null) {
                ktVar = new kt();
                a2.e = ktVar;
            }
            ktVar.addLast(this);
            return;
        }
        a2.h(true);
        try {
            a03 context2 = oz2Var.getContext();
            Object c = qwd.c(context2, this.h);
            oz2Var.resumeWith(obj);
            qwd.a(context2, c);
            do {
            } while (a2.j());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + bc3.d(this.e) + ']';
    }

    @Override
    public final nz2 d() {
        return this;
    }
}
