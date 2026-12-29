package defpackage;
public final class os3 extends qs3 implements tz2, wy2 {
    public static final long n = ny.a.objectFieldOffset(os3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final mz2 d;
    public final xy2 e;
    public Object f;
    public final Object h;

    public os3(mz2 mz2Var, xy2 xy2Var) {
        super(-1);
        this.d = mz2Var;
        this.e = xy2Var;
        this.f = k6f.a;
        this.h = ojg.b(xy2Var.getContext());
    }

    @Override
    public final tz2 getCallerFrame() {
        return this.e;
    }

    @Override
    public final jz2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = k6f.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object vr2Var;
        Throwable a = co9.a(obj);
        if (a == null) {
            vr2Var = obj;
        } else {
            vr2Var = new vr2(a, false);
        }
        xy2 xy2Var = this.e;
        jz2 context = xy2Var.getContext();
        mz2 mz2Var = this.d;
        if (mz2Var.e(context)) {
            this.f = vr2Var;
            this.c = 0;
            mz2Var.d(xy2Var.getContext(), this);
            return;
        }
        g84 a2 = cpe.a();
        if (a2.c >= 4294967296L) {
            this.f = vr2Var;
            this.c = 0;
            vt vtVar = a2.e;
            if (vtVar == null) {
                vtVar = new vt();
                a2.e = vtVar;
            }
            vtVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            jz2 context2 = xy2Var.getContext();
            Object c = ojg.c(context2, this.h);
            xy2Var.resumeWith(obj);
            ojg.a(context2, c);
            do {
            } while (a2.m());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + mb3.b(this.e) + ']';
    }

    @Override
    public final wy2 d() {
        return this;
    }
}
