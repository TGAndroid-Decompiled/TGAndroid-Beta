package defpackage;
public final class j0a extends vy2 implements fr4 {
    public final fr4 a;
    public final hz2 b;
    public final int c;
    public hz2 d;
    public uy2 e;

    public j0a(fr4 fr4Var, hz2 hz2Var) {
        super(tr2.c, z54.a);
        this.a = fr4Var;
        this.b = hz2Var;
        this.c = ((Number) hz2Var.fold(0, new to2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, uy2 uy2Var) {
        try {
            Object d = d(uy2Var, obj);
            if (d == qz2.a) {
                return d;
            }
            return j4f.a;
        } catch (Throwable th) {
            this.d = new ju3(uy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.uy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0a.d(uy2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.e;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    @Override
    public final hz2 getContext() {
        hz2 hz2Var = this.d;
        if (hz2Var == null) {
            return z54.a;
        }
        return hz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = jm9.a(obj);
        if (a != null) {
            this.d = new ju3(getContext(), a);
        }
        uy2 uy2Var = this.e;
        if (uy2Var != null) {
            uy2Var.resumeWith(obj);
        }
        return qz2.a;
    }
}
