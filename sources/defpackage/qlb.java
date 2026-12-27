package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class qlb {
    public final String a;
    public final x06 b;
    public final x06 c;
    public final x06 d;

    public qlb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = x06.b(hashMap);
        this.c = x06.b(hashMap2);
        this.d = x06.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qlb) {
                qlb qlbVar = (qlb) obj;
                if (Objects.equals(this.a, qlbVar.a) && this.b.equals(qlbVar.b) && this.c.equals(qlbVar.c) && this.d.equals(qlbVar.d)) {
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
