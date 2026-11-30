package defpackage;
public final class pu9 extends jx2 implements kn4 {
    public final kn4 a;
    public final vx2 b;
    public final int c;
    public vx2 d;
    public ix2 e;

    public pu9(kn4 kn4Var, vx2 vx2Var) {
        super(gq2.c, d34.a);
        this.a = kn4Var;
        this.b = vx2Var;
        this.c = ((Number) vx2Var.fold(0, new gn2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, ix2 ix2Var) {
        try {
            Object d = d(ix2Var, obj);
            if (d == ey2.a) {
                return d;
            }
            return xbc.a;
        } catch (Throwable th) {
            this.d = new er3(ix2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.ix2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu9.d(ix2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.e;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    @Override
    public final vx2 getContext() {
        vx2 vx2Var = this.d;
        if (vx2Var == null) {
            return d34.a;
        }
        return vx2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = rg9.a(obj);
        if (a != null) {
            this.d = new er3(getContext(), a);
        }
        ix2 ix2Var = this.e;
        if (ix2Var != null) {
            ix2Var.resumeWith(obj);
        }
        return ey2.a;
    }
}
