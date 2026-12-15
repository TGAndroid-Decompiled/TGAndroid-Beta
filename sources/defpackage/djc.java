package defpackage;
public final class djc extends g3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public djc(defpackage.qz2 r3, defpackage.d03 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.djc.<init>(qz2, d03):void");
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
        this.f.set(new f68(d03Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            f68 f68Var = (f68) this.f.get();
            if (f68Var != null) {
                etd.a((d03) f68Var.a, f68Var.b);
            }
            this.f.remove();
        }
        Object a = bae.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        djc djcVar = null;
        Object c = etd.c(context, null);
        if (c != etd.a) {
            djcVar = dpe.c(qz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (djcVar != null && !djcVar.S()) {
                return;
            }
            etd.a(context, c);
        } catch (Throwable th) {
            if (djcVar == null || djcVar.S()) {
                etd.a(context, c);
            }
            throw th;
        }
    }
}
