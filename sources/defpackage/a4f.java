package defpackage;
public final class a4f extends n2a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public a4f(defpackage.uy2 r3, defpackage.hz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4f.<init>(uy2, hz2):void");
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

    public final void T(hz2 hz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new m68(hz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            m68 m68Var = (m68) this.f.get();
            if (m68Var != null) {
                wfg.a((hz2) m68Var.a, m68Var.b);
            }
            this.f.remove();
        }
        Object a = sch.a(obj);
        uy2 uy2Var = this.e;
        hz2 context = uy2Var.getContext();
        a4f a4fVar = null;
        Object c = wfg.c(context, null);
        if (c != wfg.a) {
            a4fVar = xdh.c(uy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (a4fVar != null && !a4fVar.S()) {
                return;
            }
            wfg.a(context, c);
        } catch (Throwable th) {
            if (a4fVar == null || a4fVar.S()) {
                wfg.a(context, c);
            }
            throw th;
        }
    }
}
