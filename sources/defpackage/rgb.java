package defpackage;

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;
public final class rgb {
    public final long a;
    public final int b;

    public rgb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static rgb a(int i, long j) {
        return new rgb(j, i);
    }

    public static rgb b(fi7 fi7Var) {
        if (fi7Var == null) {
            return null;
        }
        TLRPC.Message message = fi7Var.k;
        if (message != null && ((message.isThreadMessage || fi7Var.w3()) && fi7Var.k.fwd_from != null)) {
            return new rgb(fi7Var.d1(), fi7Var.k.fwd_from.saved_from_msg_id);
        }
        return new rgb(fi7.E0(fi7Var.k), fi7Var.i1());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rgb) {
            rgb rgbVar = (rgb) obj;
            if (rgbVar.a == this.a && rgbVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
