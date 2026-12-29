package defpackage;
public final class c2a extends xy2 implements gr4 {
    public final gr4 a;
    public final jz2 b;
    public final int c;
    public jz2 d;
    public wy2 e;

    public c2a(gr4 gr4Var, jz2 jz2Var) {
        super(ur2.c, a64.a);
        this.a = gr4Var;
        this.b = jz2Var;
        this.c = ((Number) jz2Var.fold(0, new uo2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        try {
            Object d = d(wy2Var, obj);
            if (d == sz2.a) {
                return d;
            }
            return a8f.a;
        } catch (Throwable th) {
            this.d = new ku3(wy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.wy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c2a.d(wy2, java.lang.Object):java.lang.Object");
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
            return a64.a;
        }
        return jz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = co9.a(obj);
        if (a != null) {
            this.d = new ku3(getContext(), a);
        }
        wy2 wy2Var = this.e;
        if (wy2Var != null) {
            wy2Var.resumeWith(obj);
        }
        return sz2.a;
    }
}
