package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class bcb {
    public final String a;
    public final jv5 b;
    public final jv5 c;
    public final jv5 d;

    public bcb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = jv5.b(hashMap);
        this.c = jv5.b(hashMap2);
        this.d = jv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bcb) {
                bcb bcbVar = (bcb) obj;
                if (Objects.equals(this.a, bcbVar.a) && this.b.equals(bcbVar.b) && this.c.equals(bcbVar.c) && this.d.equals(bcbVar.d)) {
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
