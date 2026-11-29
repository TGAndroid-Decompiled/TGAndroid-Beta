package defpackage;
public final class acc extends cx9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public acc(defpackage.fy2 r3, defpackage.sy2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.<init>(fy2, sy2):void");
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

    public final void T(sy2 sy2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new a08(sy2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            a08 a08Var = (a08) this.f.get();
            if (a08Var != null) {
                lld.a((sy2) a08Var.a, a08Var.b);
            }
            this.f.remove();
        }
        Object a = r1e.a(obj);
        fy2 fy2Var = this.e;
        sy2 context = fy2Var.getContext();
        acc accVar = null;
        Object c = lld.c(context, null);
        if (c != lld.a) {
            accVar = wge.c(fy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (accVar != null && !accVar.S()) {
                return;
            }
            lld.a(context, c);
        } catch (Throwable th) {
            if (accVar == null || accVar.S()) {
                lld.a(context, c);
            }
            throw th;
        }
    }
}
