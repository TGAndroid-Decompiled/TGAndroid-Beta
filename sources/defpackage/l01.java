package defpackage;

import java.util.LinkedHashMap;
public final class l01 {
    public final long a;
    public int b;
    public j01 c;
    public j01 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public l01(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (t01 t01Var : this.k.values()) {
                if (t01Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
