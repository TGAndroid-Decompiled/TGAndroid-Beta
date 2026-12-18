package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
public final class ikc {
    public final int a;
    public final ew4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public ikc(int i, ew4 ew4Var) {
        this.a = i;
        this.b = ew4Var;
    }

    public final int a() {
        ew4 ew4Var = this.b;
        if (ns7.i(ew4Var.t)) {
            int i = ew4Var.P;
            if (i != -1) {
                return i;
            }
            return 48000;
        }
        return 90000;
    }
}
