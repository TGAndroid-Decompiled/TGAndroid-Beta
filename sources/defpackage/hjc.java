package defpackage;
public final class hjc extends j3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public hjc(defpackage.qz2 r3, defpackage.d03 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hjc.<init>(qz2, d03):void");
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
        this.f.set(new i68(d03Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            i68 i68Var = (i68) this.f.get();
            if (i68Var != null) {
                itd.a((d03) i68Var.a, i68Var.b);
            }
            this.f.remove();
        }
        Object a = fae.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        hjc hjcVar = null;
        Object c = itd.c(context, null);
        if (c != itd.a) {
            hjcVar = hpe.c(qz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (hjcVar != null && !hjcVar.S()) {
                return;
            }
            itd.a(context, c);
        } catch (Throwable th) {
            if (hjcVar == null || hjcVar.S()) {
                itd.a(context, c);
            }
            throw th;
        }
    }
}
