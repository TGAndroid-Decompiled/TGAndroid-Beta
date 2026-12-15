package defpackage;
public final class mm9 extends b4 {
    public final boolean m(ne6 ne6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (ne6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(ne6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, ne6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    ne6Var.b(y3Var, nr3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        v3Var = new v3(th);
                    } catch (Throwable unused) {
                        v3Var = v3.b;
                    }
                    b4.f.b(this, y3Var, v3Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof u3) {
            ne6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
