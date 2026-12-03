package defpackage;
public final class px9 extends xy2 implements fp4 {
    public final fp4 a;
    public final jz2 b;
    public final int c;
    public jz2 d;
    public wy2 e;

    public px9(fp4 fp4Var, jz2 jz2Var) {
        super(nr2.c, x44.a);
        this.a = fp4Var;
        this.b = jz2Var;
        this.c = ((Number) jz2Var.fold(0, new no2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        try {
            Object d = d(wy2Var, obj);
            if (d == sz2.a) {
                return d;
            }
            return ffc.a;
        } catch (Throwable th) {
            this.d = new vs3(wy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.wy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px9.d(wy2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.e;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override
    public final jz2 getContext() {
        jz2 jz2Var = this.d;
        if (jz2Var == null) {
            return x44.a;
        }
        return jz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = rj9.a(obj);
        if (a != null) {
            this.d = new vs3(getContext(), a);
        }
        wy2 wy2Var = this.e;
        if (wy2Var != null) {
            wy2Var.resumeWith(obj);
        }
        return sz2.a;
    }
}
