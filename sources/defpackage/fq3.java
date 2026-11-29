package defpackage;
public final class fq3 extends hq3 implements cz2, fy2 {
    public static final long n = fy.a.objectFieldOffset(fq3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final vy2 d;
    public final gy2 e;
    public Object f;
    public final Object h;

    public fq3(vy2 vy2Var, gy2 gy2Var) {
        super(-1);
        this.d = vy2Var;
        this.e = gy2Var;
        this.f = tac.a;
        this.h = lld.b(gy2Var.getContext());
    }

    @Override
    public final cz2 getCallerFrame() {
        return this.e;
    }

    @Override
    public final sy2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = tac.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object er2Var;
        Throwable a = bh9.a(obj);
        if (a == null) {
            er2Var = obj;
        } else {
            er2Var = new er2(a, false);
        }
        gy2 gy2Var = this.e;
        sy2 context = gy2Var.getContext();
        vy2 vy2Var = this.d;
        if (vy2Var.d(context)) {
            this.f = er2Var;
            this.c = 0;
            vy2Var.c(gy2Var.getContext(), this);
            return;
        }
        d64 a2 = fub.a();
        if (a2.c >= 4294967296L) {
            this.f = er2Var;
            this.c = 0;
            lt ltVar = a2.e;
            if (ltVar == null) {
                ltVar = new lt();
                a2.e = ltVar;
            }
            ltVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            sy2 context2 = gy2Var.getContext();
            Object c = lld.c(context2, this.h);
            gy2Var.resumeWith(obj);
            lld.a(context2, c);
            do {
            } while (a2.i());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ta3.d(this.e) + ']';
    }

    @Override
    public final fy2 d() {
        return this;
    }
}
