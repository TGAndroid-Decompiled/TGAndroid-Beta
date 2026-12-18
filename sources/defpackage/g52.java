package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class g52 {
    public final int a;
    public final long b;

    public g52(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static g52 a(Object obj) {
        if (obj instanceof dz2) {
            return new g52(2, ((dz2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new g52(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g52.class == obj.getClass()) {
                g52 g52Var = (g52) obj;
                if (this.b == g52Var.b && this.a == g52Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(wz8.b(this.a), Long.valueOf(this.b));
    }
}
