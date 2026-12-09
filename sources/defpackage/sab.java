package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class sab {
    public final String a;
    public final gu5 b;
    public final gu5 c;
    public final gu5 d;

    public sab(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = gu5.b(hashMap);
        this.c = gu5.b(hashMap2);
        this.d = gu5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sab) {
                sab sabVar = (sab) obj;
                if (Objects.equals(this.a, sabVar.a) && this.b.equals(sabVar.b) && this.c.equals(sabVar.c) && this.d.equals(sabVar.d)) {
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
