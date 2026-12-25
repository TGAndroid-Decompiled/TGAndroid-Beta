package defpackage;
public final class g9a extends w13 implements hv4 {
    public final hv4 a;
    public final i23 b;
    public final int c;
    public i23 d;
    public v13 e;

    public g9a(hv4 hv4Var, i23 i23Var) {
        super(ou2.c, t94.a);
        this.a = hv4Var;
        this.b = i23Var;
        this.c = ((Number) i23Var.fold(0, new or2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, v13 v13Var) {
        try {
            Object d = d(v13Var, obj);
            if (d == r23.a) {
                return d;
            }
            return etc.a;
        } catch (Throwable th) {
            this.d = new px3(v13Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.v13 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g9a.d(v13, java.lang.Object):java.lang.Object");
    }

    @Override
    public final s23 getCallerFrame() {
        v13 v13Var = this.e;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }

    @Override
    public final i23 getContext() {
        i23 i23Var = this.d;
        if (i23Var == null) {
            return t94.a;
        }
        return i23Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = uu9.a(obj);
        if (a != null) {
            this.d = new px3(getContext(), a);
        }
        v13 v13Var = this.e;
        if (v13Var != null) {
            v13Var.resumeWith(obj);
        }
        return r23.a;
    }
}
