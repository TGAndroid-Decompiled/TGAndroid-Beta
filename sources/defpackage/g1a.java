package defpackage;
public final class g1a extends rz2 implements lq4 {
    public final lq4 a;
    public final d03 b;
    public final int c;
    public d03 d;
    public qz2 e;

    public g1a(lq4 lq4Var, d03 d03Var) {
        super(is2.c, v54.a);
        this.a = lq4Var;
        this.b = d03Var;
        this.c = ((Number) d03Var.fold(0, new jp2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        try {
            Object d = d(qz2Var, obj);
            if (d == m03.a) {
                return d;
            }
            return qjc.a;
        } catch (Throwable th) {
            this.d = new ut3(qz2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.qz2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g1a.d(qz2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.e;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override
    public final d03 getContext() {
        d03 d03Var = this.d;
        if (d03Var == null) {
            return v54.a;
        }
        return d03Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = fn9.a(obj);
        if (a != null) {
            this.d = new ut3(getContext(), a);
        }
        qz2 qz2Var = this.e;
        if (qz2Var != null) {
            qz2Var.resumeWith(obj);
        }
        return m03.a;
    }
}
