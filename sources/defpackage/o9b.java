package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class o9b {
    public final String a;
    public final vs5 b;
    public final vs5 c;
    public final vs5 d;

    public o9b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = vs5.b(hashMap);
        this.c = vs5.b(hashMap2);
        this.d = vs5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o9b) {
                o9b o9bVar = (o9b) obj;
                if (Objects.equals(this.a, o9bVar.a) && this.b.equals(o9bVar.b) && this.c.equals(o9bVar.c) && this.d.equals(o9bVar.d)) {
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
