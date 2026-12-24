package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class aeb {
    public final String a;
    public final pv5 b;
    public final pv5 c;
    public final pv5 d;

    public aeb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = pv5.b(hashMap);
        this.c = pv5.b(hashMap2);
        this.d = pv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aeb) {
                aeb aebVar = (aeb) obj;
                if (Objects.equals(this.a, aebVar.a) && this.b.equals(aebVar.b) && this.c.equals(aebVar.c) && this.d.equals(aebVar.d)) {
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
