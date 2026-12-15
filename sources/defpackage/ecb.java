package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class ecb {
    public final String a;
    public final dv5 b;
    public final dv5 c;
    public final dv5 d;

    public ecb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = dv5.b(hashMap);
        this.c = dv5.b(hashMap2);
        this.d = dv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ecb) {
                ecb ecbVar = (ecb) obj;
                if (Objects.equals(this.a, ecbVar.a) && this.b.equals(ecbVar.b) && this.c.equals(ecbVar.c) && this.d.equals(ecbVar.d)) {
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
