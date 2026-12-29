package defpackage;

import java.util.Arrays;
public final class hyg {
    public final hbi a;
    public final Boolean b;
    public final iii c;

    public hyg(sbg sbgVar) {
        this.a = (hbi) sbgVar.b;
        this.b = (Boolean) sbgVar.c;
        this.c = (iii) sbgVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hyg)) {
            return false;
        }
        hyg hygVar = (hyg) obj;
        if (kxh.a(this.a, hygVar.a) && kxh.a(this.b, hygVar.b) && kxh.a(null, null) && kxh.a(this.c, hygVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
