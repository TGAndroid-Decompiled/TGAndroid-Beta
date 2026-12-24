package defpackage;

import java.util.LinkedHashMap;
public final class t01 {
    public final long a;
    public int b;
    public r01 c;
    public r01 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public t01(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (b11 b11Var : this.k.values()) {
                if (b11Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
