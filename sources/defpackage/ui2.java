package defpackage;

import java.lang.reflect.Method;
public final class ui2 {
    public final byte a;
    public final Method b;

    public ui2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ui2) {
                ui2 ui2Var = (ui2) obj;
                if (this.a == ui2Var.a && this.b.getName().equals(ui2Var.b.getName())) {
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
