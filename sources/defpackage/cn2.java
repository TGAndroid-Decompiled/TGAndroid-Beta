package defpackage;

import java.lang.reflect.Method;
public final class cn2 {
    public final byte a;
    public final Method b;

    public cn2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cn2) {
                cn2 cn2Var = (cn2) obj;
                if (this.a == cn2Var.a && this.b.getName().equals(cn2Var.b.getName())) {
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
