package defpackage;
public final class ew9 extends ix2 implements uo4 {
    public final uo4 a;
    public final ux2 b;
    public final int c;
    public ux2 d;
    public hx2 e;

    public ew9(uo4 uo4Var, ux2 ux2Var) {
        super(eq2.c, c44.a);
        this.a = uo4Var;
        this.b = ux2Var;
        this.c = ((Number) ux2Var.fold(0, new gn2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, hx2 hx2Var) {
        try {
            Object d = d(hx2Var, obj);
            if (d == dy2.a) {
                return d;
            }
            return fgf.a;
        } catch (Throwable th) {
            this.d = new us3(hx2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.hx2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew9.d(hx2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.e;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    @Override
    public final ux2 getContext() {
        ux2 ux2Var = this.d;
        if (ux2Var == null) {
            return c44.a;
        }
        return ux2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = pi9.a(obj);
        if (a != null) {
            this.d = new us3(getContext(), a);
        }
        hx2 hx2Var = this.e;
        if (hx2Var != null) {
            hx2Var.resumeWith(obj);
        }
        return dy2.a;
    }
}
