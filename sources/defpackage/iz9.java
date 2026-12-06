package defpackage;
public final class iz9 extends cz2 implements rp4 {
    public final rp4 a;
    public final oz2 b;
    public final int c;
    public oz2 d;
    public bz2 e;

    public iz9(rp4 rp4Var, oz2 oz2Var) {
        super(sr2.c, c54.a);
        this.a = rp4Var;
        this.b = oz2Var;
        this.c = ((Number) oz2Var.fold(0, new so2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, bz2 bz2Var) {
        try {
            Object d = d(bz2Var, obj);
            if (d == xz2.a) {
                return d;
            }
            return chc.a;
        } catch (Throwable th) {
            this.d = new bt3(bz2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.bz2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz9.d(bz2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.e;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    @Override
    public final oz2 getContext() {
        oz2 oz2Var = this.d;
        if (oz2Var == null) {
            return c54.a;
        }
        return oz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = jl9.a(obj);
        if (a != null) {
            this.d = new bt3(getContext(), a);
        }
        bz2 bz2Var = this.e;
        if (bz2Var != null) {
            bz2Var.resumeWith(obj);
        }
        return xz2.a;
    }
}
