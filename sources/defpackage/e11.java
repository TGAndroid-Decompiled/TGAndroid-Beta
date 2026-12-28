package defpackage;

import java.util.LinkedHashMap;
public final class e11 {
    public final long a;
    public int b;
    public c11 c;
    public c11 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public e11(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (m11 m11Var : this.k.values()) {
                if (m11Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
