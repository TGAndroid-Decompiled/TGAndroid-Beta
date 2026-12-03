package defpackage;

import java.lang.reflect.Method;
public final class ck2 {
    public final byte a;
    public final Method b;

    public ck2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ck2) {
                ck2 ck2Var = (ck2) obj;
                if (this.a == ck2Var.a && this.b.getName().equals(ck2Var.b.getName())) {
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
