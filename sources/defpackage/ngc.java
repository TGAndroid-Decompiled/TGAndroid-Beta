package defpackage;
public final class ngc extends a1a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public ngc(defpackage.wy2 r3, defpackage.jz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngc.<init>(wy2, jz2):void");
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
        this.f.set(new y38(jz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            y38 y38Var = (y38) this.f.get();
            if (y38Var != null) {
                mqd.a((jz2) y38Var.a, y38Var.b);
            }
            this.f.remove();
        }
        Object a = b7e.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        ngc ngcVar = null;
        Object c = mqd.c(context, null);
        if (c != mqd.a) {
            ngcVar = dme.c(wy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (ngcVar != null && !ngcVar.S()) {
                return;
            }
            mqd.a(context, c);
        } catch (Throwable th) {
            if (ngcVar == null || ngcVar.S()) {
                mqd.a(context, c);
            }
            throw th;
        }
    }
}
