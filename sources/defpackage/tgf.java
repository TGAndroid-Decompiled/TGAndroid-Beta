package defpackage;

import java.util.Arrays;
public final class tgf {
    public final qgf a;
    public final Integer b;

    public tgf(bec becVar) {
        this.a = (qgf) becVar.b;
        this.b = (Integer) becVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tgf)) {
            return false;
        }
        tgf tgfVar = (tgf) obj;
        if (o3f.a(this.a, tgfVar.a) && o3f.a(this.b, tgfVar.b) && o3f.a(null, null) && o3f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
