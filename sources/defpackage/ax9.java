package defpackage;
public final class ax9 extends ey2 implements mo4 {
    public final mo4 a;
    public final qy2 b;
    public final int c;
    public qy2 d;
    public dy2 e;

    public ax9(mo4 mo4Var, qy2 qy2Var) {
        super(ar2.c, c44.a);
        this.a = mo4Var;
        this.b = qy2Var;
        this.c = ((Number) qy2Var.fold(0, new ao2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, dy2 dy2Var) {
        try {
            Object d = d(dy2Var, obj);
            if (d == zy2.a) {
                return d;
            }
            return lec.a;
        } catch (Throwable th) {
            this.d = new bs3(dy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.dy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax9.d(dy2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.e;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    @Override
    public final qy2 getContext() {
        qy2 qy2Var = this.d;
        if (qy2Var == null) {
            return c44.a;
        }
        return qy2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = cj9.a(obj);
        if (a != null) {
            this.d = new bs3(getContext(), a);
        }
        dy2 dy2Var = this.e;
        if (dy2Var != null) {
            dy2Var.resumeWith(obj);
        }
        return zy2.a;
    }
}
