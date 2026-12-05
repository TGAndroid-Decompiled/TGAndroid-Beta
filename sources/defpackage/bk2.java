package defpackage;

import java.lang.reflect.Method;
public final class bk2 {
    public final byte a;
    public final Method b;

    public bk2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bk2) {
                bk2 bk2Var = (bk2) obj;
                if (this.a == bk2Var.a && this.b.getName().equals(bk2Var.b.getName())) {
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
