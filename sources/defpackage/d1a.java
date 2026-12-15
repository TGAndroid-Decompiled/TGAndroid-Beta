package defpackage;
public final class d1a extends rz2 implements kq4 {
    public final kq4 a;
    public final d03 b;
    public final int c;
    public d03 d;
    public qz2 e;

    public d1a(kq4 kq4Var, d03 d03Var) {
        super(is2.c, u54.a);
        this.a = kq4Var;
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
            return mjc.a;
        } catch (Throwable th) {
            this.d = new tt3(qz2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.qz2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1a.d(qz2, java.lang.Object):java.lang.Object");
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
            return u54.a;
        }
        return d03Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = cn9.a(obj);
        if (a != null) {
            this.d = new tt3(getContext(), a);
        }
        qz2 qz2Var = this.e;
        if (qz2Var != null) {
            qz2Var.resumeWith(obj);
        }
        return m03.a;
    }
}
