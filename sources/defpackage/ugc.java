package defpackage;
public final class ugc extends l1a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public ugc(defpackage.bz2 r3, defpackage.oz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugc.<init>(bz2, oz2):void");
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

    public final void T(oz2 oz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new e48(oz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            e48 e48Var = (e48) this.f.get();
            if (e48Var != null) {
                qqd.a((oz2) e48Var.a, e48Var.b);
            }
            this.f.remove();
        }
        Object a = g7e.a(obj);
        bz2 bz2Var = this.e;
        oz2 context = bz2Var.getContext();
        ugc ugcVar = null;
        Object c = qqd.c(context, null);
        if (c != qqd.a) {
            ugcVar = jme.c(bz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (ugcVar != null && !ugcVar.S()) {
                return;
            }
            qqd.a(context, c);
        } catch (Throwable th) {
            if (ugcVar == null || ugcVar.S()) {
                qqd.a(context, c);
            }
            throw th;
        }
    }
}
