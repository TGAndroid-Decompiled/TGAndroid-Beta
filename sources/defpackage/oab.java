package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class oab {
    public final String a;
    public final fu5 b;
    public final fu5 c;
    public final fu5 d;

    public oab(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = fu5.b(hashMap);
        this.c = fu5.b(hashMap2);
        this.d = fu5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oab) {
                oab oabVar = (oab) obj;
                if (Objects.equals(this.a, oabVar.a) && this.b.equals(oabVar.b) && this.c.equals(oabVar.c) && this.d.equals(oabVar.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
