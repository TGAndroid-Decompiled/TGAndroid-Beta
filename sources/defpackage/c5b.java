package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class c5b {
    public final String a;
    public final oq5 b;
    public final oq5 c;
    public final oq5 d;

    public c5b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = oq5.b(hashMap);
        this.c = oq5.b(hashMap2);
        this.d = oq5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c5b) {
                c5b c5bVar = (c5b) obj;
                if (Objects.equals(this.a, c5bVar.a) && this.b.equals(c5bVar.b) && this.c.equals(c5bVar.c) && this.d.equals(c5bVar.d)) {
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
