package defpackage;
public final class hr3 extends jr3 implements a03, dz2 {
    public static final long n = ay.a.objectFieldOffset(hr3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final tz2 d;
    public final ez2 e;
    public Object f;
    public final Object h;

    public hr3(tz2 tz2Var, ez2 ez2Var) {
        super(-1);
        this.d = tz2Var;
        this.e = ez2Var;
        this.f = vfc.a;
        this.h = crd.b(ez2Var.getContext());
    }

    @Override
    public final a03 getCallerFrame() {
        return this.e;
    }

    @Override
    public final qz2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = vfc.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object xr2Var;
        Throwable a = vl9.a(obj);
        if (a == null) {
            xr2Var = obj;
        } else {
            xr2Var = new xr2(a, false);
        }
        ez2 ez2Var = this.e;
        qz2 context = ez2Var.getContext();
        tz2 tz2Var = this.d;
        if (tz2Var.d(context)) {
            this.f = xr2Var;
            this.c = 0;
            tz2Var.c(ez2Var.getContext(), this);
            return;
        }
        h74 a2 = mzb.a();
        if (a2.c >= 4294967296L) {
            this.f = xr2Var;
            this.c = 0;
            jt jtVar = a2.e;
            if (jtVar == null) {
                jtVar = new jt();
                a2.e = jtVar;
            }
            jtVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            qz2 context2 = ez2Var.getContext();
            Object c = crd.c(context2, this.h);
            ez2Var.resumeWith(obj);
            crd.a(context2, c);
            do {
            } while (a2.i());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + sb3.d(this.e) + ']';
    }

    @Override
    public final dz2 d() {
        return this;
    }
}
