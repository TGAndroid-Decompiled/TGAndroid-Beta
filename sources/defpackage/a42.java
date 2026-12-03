package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class a42 {
    public final int a;
    public final long b;

    public a42(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static a42 a(Object obj) {
        if (obj instanceof gx2) {
            return new a42(2, ((gx2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new a42(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a42.class == obj.getClass()) {
                a42 a42Var = (a42) obj;
                if (this.b == a42Var.b && this.a == a42Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(op8.b(this.a), Long.valueOf(this.b));
    }
}
