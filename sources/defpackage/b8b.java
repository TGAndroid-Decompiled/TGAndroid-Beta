package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class b8b {
    public final String a;
    public final ns5 b;
    public final ns5 c;
    public final ns5 d;

    public b8b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = ns5.b(hashMap);
        this.c = ns5.b(hashMap2);
        this.d = ns5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b8b) {
                b8b b8bVar = (b8b) obj;
                if (Objects.equals(this.a, b8bVar.a) && this.b.equals(b8bVar.b) && this.c.equals(b8bVar.c) && this.d.equals(b8bVar.d)) {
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
