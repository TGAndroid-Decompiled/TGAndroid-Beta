package defpackage;
public final class ns3 extends ps3 implements rz2, uy2 {
    public static final long n = ny.a.objectFieldOffset(ns3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final kz2 d;
    public final vy2 e;
    public Object f;
    public final Object h;

    public ns3(kz2 kz2Var, vy2 vy2Var) {
        super(-1);
        this.d = kz2Var;
        this.e = vy2Var;
        this.f = l1g.a;
        this.h = wfg.b(vy2Var.getContext());
    }

    @Override
    public final rz2 getCallerFrame() {
        return this.e;
    }

    @Override
    public final hz2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = l1g.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object ur2Var;
        Throwable a = jm9.a(obj);
        if (a == null) {
            ur2Var = obj;
        } else {
            ur2Var = new ur2(a, false);
        }
        vy2 vy2Var = this.e;
        hz2 context = vy2Var.getContext();
        kz2 kz2Var = this.d;
        if (kz2Var.e(context)) {
            this.f = ur2Var;
            this.c = 0;
            kz2Var.d(vy2Var.getContext(), this);
            return;
        }
        f84 a2 = eme.a();
        if (a2.c >= 4294967296L) {
            this.f = ur2Var;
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
            hz2 context2 = vy2Var.getContext();
            Object c = wfg.c(context2, this.h);
            vy2Var.resumeWith(obj);
            wfg.a(context2, c);
            do {
            } while (a2.m());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + lb3.b(this.e) + ']';
    }

    @Override
    public final uy2 d() {
        return this;
    }
}
