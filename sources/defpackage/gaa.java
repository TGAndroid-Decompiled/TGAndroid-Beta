package defpackage;
public final class gaa extends y13 implements jv4 {
    public final jv4 a;
    public final k23 b;
    public final int c;
    public k23 d;
    public x13 e;

    public gaa(jv4 jv4Var, k23 k23Var) {
        super(qu2.c, v94.a);
        this.a = jv4Var;
        this.b = k23Var;
        this.c = ((Number) k23Var.fold(0, new qr2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, x13 x13Var) {
        try {
            Object d = d(x13Var, obj);
            if (d == t23.a) {
                return d;
            }
            return nuc.a;
        } catch (Throwable th) {
            this.d = new rx3(x13Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.x13 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gaa.d(x13, java.lang.Object):java.lang.Object");
    }

    @Override
    public final u23 getCallerFrame() {
        x13 x13Var = this.e;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    @Override
    public final k23 getContext() {
        k23 k23Var = this.d;
        if (k23Var == null) {
            return v94.a;
        }
        return k23Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = uv9.a(obj);
        if (a != null) {
            this.d = new rx3(getContext(), a);
        }
        x13 x13Var = this.e;
        if (x13Var != null) {
            x13Var.resumeWith(obj);
        }
        return t23.a;
    }
}
