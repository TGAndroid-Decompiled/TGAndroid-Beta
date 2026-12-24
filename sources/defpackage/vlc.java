package defpackage;
public final class vlc extends d5a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public vlc(defpackage.nz2 r3, defpackage.a03 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vlc.<init>(nz2, a03):void");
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

    public final void T(a03 a03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new z78(a03Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            z78 z78Var = (z78) this.f.get();
            if (z78Var != null) {
                qwd.a((a03) z78Var.a, z78Var.b);
            }
            this.f.remove();
        }
        Object a = ade.a(obj);
        nz2 nz2Var = this.e;
        a03 context = nz2Var.getContext();
        vlc vlcVar = null;
        Object c = qwd.c(context, null);
        if (c != qwd.a) {
            vlcVar = ese.c(nz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (vlcVar != null && !vlcVar.S()) {
                return;
            }
            qwd.a(context, c);
        } catch (Throwable th) {
            if (vlcVar == null || vlcVar.S()) {
                qwd.a(context, c);
            }
            throw th;
        }
    }
}
