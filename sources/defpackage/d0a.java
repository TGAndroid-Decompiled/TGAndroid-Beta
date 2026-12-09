package defpackage;
public final class d0a extends hz2 implements xp4 {
    public final xp4 a;
    public final tz2 b;
    public final int c;
    public tz2 d;
    public gz2 e;

    public d0a(xp4 xp4Var, tz2 tz2Var) {
        super(xr2.c, g54.a);
        this.a = xp4Var;
        this.b = tz2Var;
        this.c = ((Number) tz2Var.fold(0, new xo2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, gz2 gz2Var) {
        try {
            Object d = d(gz2Var, obj);
            if (d == c03.a) {
                return d;
            }
            return whc.a;
        } catch (Throwable th) {
            this.d = new ft3(gz2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.gz2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0a.d(gz2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.e;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    @Override
    public final tz2 getContext() {
        tz2 tz2Var = this.d;
        if (tz2Var == null) {
            return g54.a;
        }
        return tz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = dm9.a(obj);
        if (a != null) {
            this.d = new ft3(getContext(), a);
        }
        gz2 gz2Var = this.e;
        if (gz2Var != null) {
            gz2Var.resumeWith(obj);
        }
        return c03.a;
    }
}
