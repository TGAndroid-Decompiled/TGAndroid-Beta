package defpackage;
public final class pbc extends sw9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public pbc(defpackage.ix2 r3, defpackage.vx2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pbc.<init>(ix2, vx2):void");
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

    public final void T(vx2 vx2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new oz7(vx2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            oz7 oz7Var = (oz7) this.f.get();
            if (oz7Var != null) {
                ukd.a((vx2) oz7Var.a, oz7Var.b);
            }
            this.f.remove();
        }
        Object a = m0e.a(obj);
        ix2 ix2Var = this.e;
        vx2 context = ix2Var.getContext();
        pbc pbcVar = null;
        Object c = ukd.c(context, null);
        if (c != ukd.a) {
            pbcVar = d7e.c(ix2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (pbcVar != null && !pbcVar.S()) {
                return;
            }
            ukd.a(context, c);
        } catch (Throwable th) {
            if (pbcVar == null || pbcVar.S()) {
                ukd.a(context, c);
            }
            throw th;
        }
    }
}
