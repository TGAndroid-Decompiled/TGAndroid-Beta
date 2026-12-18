package defpackage;
public final class s8a extends w03 implements eu4 {
    public final eu4 a;
    public final i13 b;
    public final int c;
    public i13 d;
    public v03 e;

    public s8a(eu4 eu4Var, i13 i13Var) {
        super(nt2.c, o84.a);
        this.a = eu4Var;
        this.b = i13Var;
        this.c = ((Number) i13Var.fold(0, new nq2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, v03 v03Var) {
        try {
            Object d = d(v03Var, obj);
            if (d == r13.a) {
                return d;
            }
            return fsc.a;
        } catch (Throwable th) {
            this.d = new kw3(v03Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.v03 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8a.d(v03, java.lang.Object):java.lang.Object");
    }

    @Override
    public final s13 getCallerFrame() {
        v03 v03Var = this.e;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    @Override
    public final i13 getContext() {
        i13 i13Var = this.d;
        if (i13Var == null) {
            return o84.a;
        }
        return i13Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = du9.a(obj);
        if (a != null) {
            this.d = new kw3(getContext(), a);
        }
        v03 v03Var = this.e;
        if (v03Var != null) {
            v03Var.resumeWith(obj);
        }
        return r13.a;
    }
}
