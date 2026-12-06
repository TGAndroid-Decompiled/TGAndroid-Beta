package defpackage;
public final class fr3 extends hr3 implements yz2, bz2 {
    public static final long n = wx.a.objectFieldOffset(fr3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final rz2 d;
    public final cz2 e;
    public Object f;
    public final Object h;

    public fr3(rz2 rz2Var, cz2 cz2Var) {
        super(-1);
        this.d = rz2Var;
        this.e = cz2Var;
        this.f = nfc.a;
        this.h = qqd.b(cz2Var.getContext());
    }

    @Override
    public final yz2 getCallerFrame() {
        return this.e;
    }

    @Override
    public final oz2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = nfc.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object tr2Var;
        Throwable a = jl9.a(obj);
        if (a == null) {
            tr2Var = obj;
        } else {
            tr2Var = new tr2(a, false);
        }
        cz2 cz2Var = this.e;
        oz2 context = cz2Var.getContext();
        rz2 rz2Var = this.d;
        if (rz2Var.d(context)) {
            this.f = tr2Var;
            this.c = 0;
            rz2Var.c(cz2Var.getContext(), this);
            return;
        }
        e74 a2 = xyb.a();
        if (a2.c >= 4294967296L) {
            this.f = tr2Var;
            this.c = 0;
            ct ctVar = a2.e;
            if (ctVar == null) {
                ctVar = new ct();
                a2.e = ctVar;
            }
            ctVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            oz2 context2 = cz2Var.getContext();
            Object c = qqd.c(context2, this.h);
            cz2Var.resumeWith(obj);
            qqd.a(context2, c);
            do {
            } while (a2.i());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + pb3.d(this.e) + ']';
    }

    @Override
    public final bz2 d() {
        return this;
    }
}
