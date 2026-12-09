package defpackage;

import java.lang.reflect.Method;
public final class kk2 {
    public final byte a;
    public final Method b;

    public kk2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kk2) {
                kk2 kk2Var = (kk2) obj;
                if (this.a == kk2Var.a && this.b.getName().equals(kk2Var.b.getName())) {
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
