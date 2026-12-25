package defpackage;

import java.util.LinkedHashMap;
public final class k21 {
    public final long a;
    public int b;
    public i21 c;
    public i21 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public k21(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (s21 s21Var : this.k.values()) {
                if (s21Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
