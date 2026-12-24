package defpackage;
public final class euc extends nca {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public euc(defpackage.x13 r3, defpackage.k23 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.euc.<init>(x13, k23):void");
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

    public final void T(k23 k23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new le8(k23Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            le8 le8Var = (le8) this.f.get();
            if (le8Var != null) {
                g6e.a((k23) le8Var.a, le8Var.b);
            }
            this.f.remove();
        }
        Object a = v1f.a(obj);
        x13 x13Var = this.e;
        k23 context = x13Var.getContext();
        euc eucVar = null;
        Object c = g6e.c(context, null);
        if (c != g6e.a) {
            eucVar = z2f.c(x13Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (eucVar != null && !eucVar.S()) {
                return;
            }
            g6e.a(context, c);
        } catch (Throwable th) {
            if (eucVar == null || eucVar.S()) {
                g6e.a(context, c);
            }
            throw th;
        }
    }
}
