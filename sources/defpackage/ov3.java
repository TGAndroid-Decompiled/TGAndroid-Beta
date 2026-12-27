package defpackage;
public final class ov3 extends qv3 implements m23, p13 {
    public static final long n = cz.a.objectFieldOffset(ov3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final f23 d;
    public final q13 e;
    public Object f;
    public final Object h;

    public ov3(f23 f23Var, q13 q13Var) {
        super(-1);
        this.d = f23Var;
        this.e = q13Var;
        this.f = ace.a;
        this.h = opf.b(q13Var.getContext());
    }

    @Override
    public final m23 getCallerFrame() {
        return this.e;
    }

    @Override
    public final c23 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = ace.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object ju2Var;
        Throwable a = pv9.a(obj);
        if (a == null) {
            ju2Var = obj;
        } else {
            ju2Var = new ju2(a, false);
        }
        q13 q13Var = this.e;
        c23 context = q13Var.getContext();
        f23 f23Var = this.d;
        if (f23Var.e(context)) {
            this.f = ju2Var;
            this.c = 0;
            f23Var.d(q13Var.getContext(), this);
            return;
        }
        ub4 a2 = zud.a();
        if (a2.c >= 4294967296L) {
            this.f = ju2Var;
            this.c = 0;
            ju juVar = a2.e;
            if (juVar == null) {
                juVar = new ju();
                a2.e = juVar;
            }
            juVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            c23 context2 = q13Var.getContext();
            Object c = opf.c(context2, this.h);
            q13Var.resumeWith(obj);
            opf.a(context2, c);
            do {
            } while (a2.m());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + ie3.b(this.e) + ']';
    }

    @Override
    public final p13 d() {
        return this;
    }
}
