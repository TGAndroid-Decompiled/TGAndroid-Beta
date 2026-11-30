package defpackage;

import java.util.Arrays;
public final class hye {
    public final xxe a;
    public final Integer b;

    public hye(z9b z9bVar) {
        this.a = (xxe) z9bVar.b;
        this.b = (Integer) z9bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hye)) {
            return false;
        }
        hye hyeVar = (hye) obj;
        if (txe.a(this.a, hyeVar.a) && txe.a(this.b, hyeVar.b) && txe.a(null, null) && txe.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
