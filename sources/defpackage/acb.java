package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class acb {
    public final String a;
    public final av5 b;
    public final av5 c;
    public final av5 d;

    public acb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = av5.b(hashMap);
        this.c = av5.b(hashMap2);
        this.d = av5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof acb) {
                acb acbVar = (acb) obj;
                if (Objects.equals(this.a, acbVar.a) && this.b.equals(acbVar.b) && this.c.equals(acbVar.c) && this.d.equals(acbVar.d)) {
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
