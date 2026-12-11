package defpackage;
public final class uz9 extends ez2 implements vp4 {
    public final vp4 a;
    public final qz2 b;
    public final int c;
    public qz2 d;
    public dz2 e;

    public uz9(vp4 vp4Var, qz2 qz2Var) {
        super(wr2.c, e54.a);
        this.a = vp4Var;
        this.b = qz2Var;
        this.c = ((Number) qz2Var.fold(0, new xo2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, dz2 dz2Var) {
        try {
            Object d = d(dz2Var, obj);
            if (d == zz2.a) {
                return d;
            }
            return mhc.a;
        } catch (Throwable th) {
            this.d = new dt3(dz2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.dz2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz9.d(dz2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final a03 getCallerFrame() {
        dz2 dz2Var = this.e;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }

    @Override
    public final qz2 getContext() {
        qz2 qz2Var = this.d;
        if (qz2Var == null) {
            return e54.a;
        }
        return qz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = vl9.a(obj);
        if (a != null) {
            this.d = new dt3(getContext(), a);
        }
        dz2 dz2Var = this.e;
        if (dz2Var != null) {
            dz2Var.resumeWith(obj);
        }
        return zz2.a;
    }
}
