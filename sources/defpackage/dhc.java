package defpackage;
public final class dhc extends x1a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public dhc(defpackage.dz2 r3, defpackage.qz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhc.<init>(dz2, qz2):void");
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

    public final void T(qz2 qz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new b58(qz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            b58 b58Var = (b58) this.f.get();
            if (b58Var != null) {
                crd.a((qz2) b58Var.a, b58Var.b);
            }
            this.f.remove();
        }
        Object a = s7e.a(obj);
        dz2 dz2Var = this.e;
        qz2 context = dz2Var.getContext();
        dhc dhcVar = null;
        Object c = crd.c(context, null);
        if (c != crd.a) {
            dhcVar = ume.c(dz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (dhcVar != null && !dhcVar.S()) {
                return;
            }
            crd.a(context, c);
        } catch (Throwable th) {
            if (dhcVar == null || dhcVar.S()) {
                crd.a(context, c);
            }
            throw th;
        }
    }
}
