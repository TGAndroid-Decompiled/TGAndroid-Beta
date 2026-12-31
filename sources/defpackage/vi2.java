package defpackage;

import java.lang.reflect.Method;
public final class vi2 {
    public final byte a;
    public final Method b;

    public vi2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vi2) {
                vi2 vi2Var = (vi2) obj;
                if (this.a == vi2Var.a && this.b.getName().equals(vi2Var.b.getName())) {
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
