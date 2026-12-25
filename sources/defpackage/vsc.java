package defpackage;
public final class vsc extends nba {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public vsc(defpackage.v13 r3, defpackage.i23 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsc.<init>(v13, i23):void");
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

    public final void T(i23 i23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new ld8(i23Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            ld8 ld8Var = (ld8) this.f.get();
            if (ld8Var != null) {
                y4e.a((i23) ld8Var.a, ld8Var.b);
            }
            this.f.remove();
        }
        Object a = s0f.a(obj);
        v13 v13Var = this.e;
        i23 context = v13Var.getContext();
        vsc vscVar = null;
        Object c = y4e.c(context, null);
        if (c != y4e.a) {
            vscVar = w1f.c(v13Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (vscVar != null && !vscVar.S()) {
                return;
            }
            y4e.a(context, c);
        } catch (Throwable th) {
            if (vscVar == null || vscVar.S()) {
                y4e.a(context, c);
            }
            throw th;
        }
    }
}
