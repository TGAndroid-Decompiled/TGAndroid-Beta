package defpackage;

import java.lang.reflect.Method;
public final class oj2 {
    public final byte a;
    public final Method b;

    public oj2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oj2) {
                oj2 oj2Var = (oj2) obj;
                if (this.a == oj2Var.a && this.b.getName().equals(oj2Var.b.getName())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.a * 31);
    }
}
