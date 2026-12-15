package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class dcb {
    public final String a;
    public final cv5 b;
    public final cv5 c;
    public final cv5 d;

    public dcb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = cv5.b(hashMap);
        this.c = cv5.b(hashMap2);
        this.d = cv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dcb) {
                dcb dcbVar = (dcb) obj;
                if (Objects.equals(this.a, dcbVar.a) && this.b.equals(dcbVar.b) && this.c.equals(dcbVar.c) && this.d.equals(dcbVar.d)) {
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
