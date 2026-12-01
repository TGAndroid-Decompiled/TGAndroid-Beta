package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class i7b {
    public final String a;
    public final sr5 b;
    public final sr5 c;
    public final sr5 d;

    public i7b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = sr5.b(hashMap);
        this.c = sr5.b(hashMap2);
        this.d = sr5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i7b) {
                i7b i7bVar = (i7b) obj;
                if (Objects.equals(this.a, i7bVar.a) && this.b.equals(i7bVar.b) && this.c.equals(i7bVar.c) && this.d.equals(i7bVar.d)) {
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
