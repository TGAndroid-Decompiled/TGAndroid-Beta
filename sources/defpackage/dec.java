package defpackage;
public final class dec extends dz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public dec(defpackage.dy2 r3, defpackage.qy2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dec.<init>(dy2, qy2):void");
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

    public final void T(qy2 qy2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new a28(qy2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            a28 a28Var = (a28) this.f.get();
            if (a28Var != null) {
                xnd.a((qy2) a28Var.a, a28Var.b);
            }
            this.f.remove();
        }
        Object a = n4e.a(obj);
        dy2 dy2Var = this.e;
        qy2 context = dy2Var.getContext();
        dec decVar = null;
        Object c = xnd.c(context, null);
        if (c != xnd.a) {
            decVar = qje.c(dy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (decVar != null && !decVar.S()) {
                return;
            }
            xnd.a(context, c);
        } catch (Throwable th) {
            if (decVar == null || decVar.S()) {
                xnd.a(context, c);
            }
            throw th;
        }
    }
}
