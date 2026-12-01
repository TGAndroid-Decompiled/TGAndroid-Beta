package defpackage;
public final class bec extends cz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public bec(defpackage.dy2 r3, defpackage.qy2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bec.<init>(dy2, qy2):void");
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
        this.f.set(new z18(qy2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            z18 z18Var = (z18) this.f.get();
            if (z18Var != null) {
                wnd.a((qy2) z18Var.a, z18Var.b);
            }
            this.f.remove();
        }
        Object a = m4e.a(obj);
        dy2 dy2Var = this.e;
        qy2 context = dy2Var.getContext();
        bec becVar = null;
        Object c = wnd.c(context, null);
        if (c != wnd.a) {
            becVar = pje.c(dy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (becVar != null && !becVar.S()) {
                return;
            }
            wnd.a(context, c);
        } catch (Throwable th) {
            if (becVar == null || becVar.S()) {
                wnd.a(context, c);
            }
            throw th;
        }
    }
}
