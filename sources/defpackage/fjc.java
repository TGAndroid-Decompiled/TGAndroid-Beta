package defpackage;
public final class fjc extends h3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public fjc(defpackage.qz2 r3, defpackage.d03 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fjc.<init>(qz2, d03):void");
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

    public final void T(d03 d03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new g68(d03Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            g68 g68Var = (g68) this.f.get();
            if (g68Var != null) {
                gtd.a((d03) g68Var.a, g68Var.b);
            }
            this.f.remove();
        }
        Object a = dae.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        fjc fjcVar = null;
        Object c = gtd.c(context, null);
        if (c != gtd.a) {
            fjcVar = fpe.c(qz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (fjcVar != null && !fjcVar.S()) {
                return;
            }
            gtd.a(context, c);
        } catch (Throwable th) {
            if (fjcVar == null || fjcVar.S()) {
                gtd.a(context, c);
            }
            throw th;
        }
    }
}
