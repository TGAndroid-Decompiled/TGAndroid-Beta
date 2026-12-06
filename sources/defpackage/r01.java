package defpackage;

import java.util.LinkedHashMap;
public final class r01 {
    public final long a;
    public int b;
    public p01 c;
    public p01 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public r01(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (z01 z01Var : this.k.values()) {
                if (z01Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
