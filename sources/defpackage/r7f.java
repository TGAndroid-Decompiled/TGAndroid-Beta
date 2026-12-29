package defpackage;
public final class r7f extends i4a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public r7f(defpackage.wy2 r3, defpackage.jz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7f.<init>(wy2, jz2):void");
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

    public final void T(jz2 jz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new e88(jz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            e88 e88Var = (e88) this.f.get();
            if (e88Var != null) {
                ojg.a((jz2) e88Var.a, e88Var.b);
            }
            this.f.remove();
        }
        Object a = ggh.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        r7f r7fVar = null;
        Object c = ojg.c(context, null);
        if (c != ojg.a) {
            r7fVar = qhh.c(wy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (r7fVar != null && !r7fVar.S()) {
                return;
            }
            ojg.a(context, c);
        } catch (Throwable th) {
            if (r7fVar == null || r7fVar.S()) {
                ojg.a(context, c);
            }
            throw th;
        }
    }
}
