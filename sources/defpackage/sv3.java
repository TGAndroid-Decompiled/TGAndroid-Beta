package defpackage;
public final class sv3 extends uv3 implements s23, v13 {
    public static final long n = ez.a.objectFieldOffset(sv3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final l23 d;
    public final w13 e;
    public Object f;
    public final Object h;

    public sv3(l23 l23Var, w13 w13Var) {
        super(-1);
        this.d = l23Var;
        this.e = w13Var;
        this.f = nrc.a;
        this.h = y4e.b(w13Var.getContext());
    }

    @Override
    public final s23 getCallerFrame() {
        return this.e;
    }

    @Override
    public final i23 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = nrc.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object pu2Var;
        Throwable a = uu9.a(obj);
        if (a == null) {
            pu2Var = obj;
        } else {
            pu2Var = new pu2(a, false);
        }
        w13 w13Var = this.e;
        i23 context = w13Var.getContext();
        l23 l23Var = this.d;
        if (l23Var.e(context)) {
            this.f = pu2Var;
            this.c = 0;
            l23Var.d(w13Var.getContext(), this);
            return;
        }
        zb4 a2 = mac.a();
        if (a2.c >= 4294967296L) {
            this.f = pu2Var;
            this.c = 0;
            lu luVar = a2.e;
            if (luVar == null) {
                luVar = new lu();
                a2.e = luVar;
            }
            luVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            i23 context2 = w13Var.getContext();
            Object c = y4e.c(context2, this.h);
            w13Var.resumeWith(obj);
            y4e.a(context2, c);
            do {
            } while (a2.m());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + oe3.d(this.e) + ']';
    }

    @Override
    public final v13 d() {
        return this;
    }
}
