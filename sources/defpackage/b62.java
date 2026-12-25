package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class b62 {
    public final int a;
    public final long b;

    public b62(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static b62 a(Object obj) {
        if (obj instanceof e03) {
            return new b62(2, ((e03) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new b62(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b62.class == obj.getClass()) {
                b62 b62Var = (b62) obj;
                if (this.b == b62Var.b && this.a == b62Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(k09.b(this.a), Long.valueOf(this.b));
    }
}
