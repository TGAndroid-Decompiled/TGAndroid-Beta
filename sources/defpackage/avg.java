package defpackage;

import java.util.Arrays;
public final class avg {
    public final syh a;
    public final Boolean b;
    public final f3i c;

    public avg(sbg sbgVar) {
        this.a = (syh) sbgVar.b;
        this.b = (Boolean) sbgVar.c;
        this.c = (f3i) sbgVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof avg)) {
            return false;
        }
        avg avgVar = (avg) obj;
        if (kxh.a(this.a, avgVar.a) && kxh.a(this.b, avgVar.b) && kxh.a(null, null) && kxh.a(this.c, avgVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
