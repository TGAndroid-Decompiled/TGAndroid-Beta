package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class i42 {
    public final int a;
    public final long b;

    public i42(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static i42 a(Object obj) {
        if (obj instanceof px2) {
            return new i42(2, ((px2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new i42(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i42.class == obj.getClass()) {
                i42 i42Var = (i42) obj;
                if (this.b == i42Var.b && this.a == i42Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(js8.b(this.a), Long.valueOf(this.b));
    }
}
