package defpackage;
public final class nu3 extends pu3 implements s13, v03 {
    public static final long n = ey.a.objectFieldOffset(nu3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final l13 d;
    public final w03 e;
    public Object f;
    public final Object h;

    public nu3(l13 l13Var, w03 w03Var) {
        super(-1);
        this.d = l13Var;
        this.e = w03Var;
        this.f = hd8.a;
        this.h = r3e.b(w03Var.getContext());
    }

    @Override
    public final s13 getCallerFrame() {
        return this.e;
    }

    @Override
    public final i13 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = hd8.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object ot2Var;
        Throwable a = du9.a(obj);
        if (a == null) {
            ot2Var = obj;
        } else {
            ot2Var = new ot2(a, false);
        }
        w03 w03Var = this.e;
        i13 context = w03Var.getContext();
        l13 l13Var = this.d;
        if (l13Var.d(context)) {
            this.f = ot2Var;
            this.c = 0;
            l13Var.c(w03Var.getContext(), this);
            return;
        }
        ua4 a2 = t9c.a();
        if (a2.c >= 4294967296L) {
            this.f = ot2Var;
            this.c = 0;
            lt ltVar = a2.e;
            if (ltVar == null) {
                ltVar = new lt();
                a2.e = ltVar;
            }
            ltVar.addLast(this);
            return;
        }
        a2.i(true);
        try {
            i13 context2 = w03Var.getContext();
            Object c = r3e.c(context2, this.h);
            w03Var.resumeWith(obj);
            r3e.a(context2, c);
            do {
            } while (a2.l());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + md3.d(this.e) + ']';
    }

    @Override
    public final v03 d() {
        return this;
    }
}
