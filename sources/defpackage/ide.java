package defpackage;
public final class ide extends fca {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public ide(defpackage.p13 r3, defpackage.c23 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ide.<init>(p13, c23):void");
    }

    public final boolean S() {
        boolean z;
        if (this.threadLocalIsSet && this.f.get() == null) {
            z = true;
        } else {
            z = false;
        }
        this.f.remove();
        return !z;
    }

    public final void T(c23 c23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new ge8(c23Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            ge8 ge8Var = (ge8) this.f.get();
            if (ge8Var != null) {
                opf.a((c23) ge8Var.a, ge8Var.b);
            }
            this.f.remove();
        }
        Object a = hlg.a(obj);
        p13 p13Var = this.e;
        c23 context = p13Var.getContext();
        ide ideVar = null;
        Object c = opf.c(context, null);
        if (c != opf.a) {
            ideVar = lmg.c(p13Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (ideVar != null && !ideVar.S()) {
                return;
            }
            opf.a(context, c);
        } catch (Throwable th) {
            if (ideVar == null || ideVar.S()) {
                opf.a(context, c);
            }
            throw th;
        }
    }
}
