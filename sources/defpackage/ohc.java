package defpackage;
public final class ohc extends g2a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public ohc(defpackage.gz2 r3, defpackage.tz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohc.<init>(gz2, tz2):void");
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

    public final void T(tz2 tz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new m58(tz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            m58 m58Var = (m58) this.f.get();
            if (m58Var != null) {
                jrd.a((tz2) m58Var.a, m58Var.b);
            }
            this.f.remove();
        }
        Object a = z7e.a(obj);
        gz2 gz2Var = this.e;
        tz2 context = gz2Var.getContext();
        ohc ohcVar = null;
        Object c = jrd.c(context, null);
        if (c != jrd.a) {
            ohcVar = cne.c(gz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (ohcVar != null && !ohcVar.S()) {
                return;
            }
            jrd.a(context, c);
        } catch (Throwable th) {
            if (ohcVar == null || ohcVar.S()) {
                jrd.a(context, c);
            }
            throw th;
        }
    }
}
