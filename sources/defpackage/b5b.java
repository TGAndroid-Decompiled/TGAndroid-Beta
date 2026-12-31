package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class b5b {
    public final String a;
    public final zr5 b;
    public final zr5 c;
    public final zr5 d;

    public b5b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = zr5.b(hashMap);
        this.c = zr5.b(hashMap2);
        this.d = zr5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b5b) {
                b5b b5bVar = (b5b) obj;
                if (Objects.equals(this.a, b5bVar.a) && this.b.equals(b5bVar.b) && this.c.equals(b5bVar.c) && this.d.equals(b5bVar.d)) {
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
