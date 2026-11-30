package defpackage;

import java.util.LinkedHashMap;
public final class oz0 {
    public final long a;
    public int b;
    public mz0 c;
    public mz0 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public oz0(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (wz0 wz0Var : this.k.values()) {
                if (wz0Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
