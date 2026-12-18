package defpackage;

import java.util.LinkedHashMap;
public final class m11 {
    public final long a;
    public int b;
    public k11 c;
    public k11 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public m11(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (u11 u11Var : this.k.values()) {
                if (u11Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
