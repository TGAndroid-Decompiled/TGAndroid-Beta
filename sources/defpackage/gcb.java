package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class gcb {
    public final String a;
    public final fv5 b;
    public final fv5 c;
    public final fv5 d;

    public gcb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = fv5.b(hashMap);
        this.c = fv5.b(hashMap2);
        this.d = fv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gcb) {
                gcb gcbVar = (gcb) obj;
                if (Objects.equals(this.a, gcbVar.a) && this.b.equals(gcbVar.b) && this.c.equals(gcbVar.c) && this.d.equals(gcbVar.d)) {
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
