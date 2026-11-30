package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class c6b {
    public final String a;
    public final wq5 b;
    public final wq5 c;
    public final wq5 d;

    public c6b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = wq5.b(hashMap);
        this.c = wq5.b(hashMap2);
        this.d = wq5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c6b) {
                c6b c6bVar = (c6b) obj;
                if (Objects.equals(this.a, c6bVar.a) && this.b.equals(c6bVar.b) && this.c.equals(c6bVar.c) && this.d.equals(c6bVar.d)) {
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
