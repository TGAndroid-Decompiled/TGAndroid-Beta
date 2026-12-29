package defpackage;

import java.lang.reflect.Method;
public final class hk2 {
    public final byte a;
    public final Method b;

    public hk2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hk2) {
                hk2 hk2Var = (hk2) obj;
                if (this.a == hk2Var.a && this.b.getName().equals(hk2Var.b.getName())) {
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
