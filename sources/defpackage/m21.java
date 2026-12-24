package defpackage;

import java.util.LinkedHashMap;
public final class m21 {
    public final long a;
    public int b;
    public k21 c;
    public k21 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public m21(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (u21 u21Var : this.k.values()) {
                if (u21Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
