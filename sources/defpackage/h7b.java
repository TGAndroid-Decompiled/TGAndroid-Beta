package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class h7b {
    public final String a;
    public final tr5 b;
    public final tr5 c;
    public final tr5 d;

    public h7b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = tr5.b(hashMap);
        this.c = tr5.b(hashMap2);
        this.d = tr5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h7b) {
                h7b h7bVar = (h7b) obj;
                if (Objects.equals(this.a, h7bVar.a) && this.b.equals(h7bVar.b) && this.c.equals(h7bVar.c) && this.d.equals(h7bVar.d)) {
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
