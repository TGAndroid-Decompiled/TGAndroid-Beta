package defpackage;

import java.lang.reflect.Method;
public final class gk2 {
    public final byte a;
    public final Method b;

    public gk2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gk2) {
                gk2 gk2Var = (gk2) obj;
                if (this.a == gk2Var.a && this.b.getName().equals(gk2Var.b.getName())) {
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
