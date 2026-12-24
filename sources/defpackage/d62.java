package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class d62 {
    public final int a;
    public final long b;

    public d62(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static d62 a(Object obj) {
        if (obj instanceof g03) {
            return new d62(2, ((g03) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new d62(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d62.class == obj.getClass()) {
                d62 d62Var = (d62) obj;
                if (this.b == d62Var.b && this.a == d62Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(j19.b(this.a), Long.valueOf(this.b));
    }
}
