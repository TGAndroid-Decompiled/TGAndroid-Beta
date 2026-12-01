package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class e7b {
    public final String a;
    public final sr5 b;
    public final sr5 c;
    public final sr5 d;

    public e7b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = sr5.b(hashMap);
        this.c = sr5.b(hashMap2);
        this.d = sr5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e7b) {
                e7b e7bVar = (e7b) obj;
                if (Objects.equals(this.a, e7bVar.a) && this.b.equals(e7bVar.b) && this.c.equals(e7bVar.c) && this.d.equals(e7bVar.d)) {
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
