package defpackage;
public final class qx9 extends yy2 implements hp4 {
    public final hp4 a;
    public final kz2 b;
    public final int c;
    public kz2 d;
    public xy2 e;

    public qx9(hp4 hp4Var, kz2 kz2Var) {
        super(or2.c, y44.a);
        this.a = hp4Var;
        this.b = kz2Var;
        this.c = ((Number) kz2Var.fold(0, new oo2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, xy2 xy2Var) {
        try {
            Object d = d(xy2Var, obj);
            if (d == tz2.a) {
                return d;
            }
            return gfc.a;
        } catch (Throwable th) {
            this.d = new ws3(xy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.xy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx9.d(xy2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final uz2 getCallerFrame() {
        xy2 xy2Var = this.e;
        if (xy2Var instanceof uz2) {
            return (uz2) xy2Var;
        }
        return null;
    }

    @Override
    public final kz2 getContext() {
        kz2 kz2Var = this.d;
        if (kz2Var == null) {
            return y44.a;
        }
        return kz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = sj9.a(obj);
        if (a != null) {
            this.d = new ws3(getContext(), a);
        }
        xy2 xy2Var = this.e;
        if (xy2Var != null) {
            xy2Var.resumeWith(obj);
        }
        return tz2.a;
    }
}
