package defpackage;
public final class cg9 extends b4 {
    public final boolean m(a96 a96Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (a96Var.isDone()) {
                if (b4.f.b(this, null, b4.h(a96Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, a96Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    a96Var.b(y3Var, yo3.a);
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
            a96Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
