package defpackage;

import java.lang.reflect.Method;
public final class an2 {
    public final byte a;
    public final Method b;

    public an2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof an2) {
                an2 an2Var = (an2) obj;
                if (this.a == an2Var.a && this.b.getName().equals(an2Var.b.getName())) {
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
