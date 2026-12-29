package defpackage;

import java.util.LinkedHashMap;
public final class f11 {
    public final long a;
    public int b;
    public d11 c;
    public d11 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public f11(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (n11 n11Var : this.k.values()) {
                if (n11Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
