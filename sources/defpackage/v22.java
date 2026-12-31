package defpackage;

import j$.util.Objects;
public final class v22 {
    public final int a;
    public final long b;

    public v22(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static v22 a(Object obj) {
        if (obj instanceof rv2) {
            return new v22(2, ((rv2) obj).a);
        }
        if (obj instanceof s8d) {
            return new v22(1, ((s8d) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && v22.class == obj.getClass()) {
                v22 v22Var = (v22) obj;
                if (this.b == v22Var.b && this.a == v22Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(qp8.b(this.a), Long.valueOf(this.b));
    }
}
