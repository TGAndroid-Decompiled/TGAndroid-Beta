package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class a8b {
    public final String a;
    public final ms5 b;
    public final ms5 c;
    public final ms5 d;

    public a8b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = ms5.b(hashMap);
        this.c = ms5.b(hashMap2);
        this.d = ms5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a8b) {
                a8b a8bVar = (a8b) obj;
                if (Objects.equals(this.a, a8bVar.a) && this.b.equals(a8bVar.b) && this.c.equals(a8bVar.c) && this.d.equals(a8bVar.d)) {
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
