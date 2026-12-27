package defpackage;

import java.lang.reflect.Method;
public final class um2 {
    public final byte a;
    public final Method b;

    public um2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof um2) {
                um2 um2Var = (um2) obj;
                if (this.a == um2Var.a && this.b.getName().equals(um2Var.b.getName())) {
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
