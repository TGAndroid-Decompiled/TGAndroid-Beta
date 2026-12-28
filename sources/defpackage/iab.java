package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class iab {
    public final String a;
    public final hv5 b;
    public final hv5 c;
    public final hv5 d;

    public iab(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = hv5.b(hashMap);
        this.c = hv5.b(hashMap2);
        this.d = hv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof iab) {
                iab iabVar = (iab) obj;
                if (Objects.equals(this.a, iabVar.a) && this.b.equals(iabVar.b) && this.c.equals(iabVar.c) && this.d.equals(iabVar.d)) {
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
