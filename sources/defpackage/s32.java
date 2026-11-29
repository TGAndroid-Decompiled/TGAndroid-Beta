package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class s32 {
    public final int a;
    public final long b;

    public s32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static s32 a(Object obj) {
        if (obj instanceof ow2) {
            return new s32(2, ((ow2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new s32(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s32.class == obj.getClass()) {
                s32 s32Var = (s32) obj;
                if (this.b == s32Var.b && this.a == s32Var.a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(um8.b(this.a), Long.valueOf(this.b));
    }
}
