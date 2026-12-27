package defpackage;

import java.util.LinkedHashMap;
public final class g21 {
    public final long a;
    public int b;
    public e21 c;
    public e21 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public g21(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (o21 o21Var : this.k.values()) {
                if (o21Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
