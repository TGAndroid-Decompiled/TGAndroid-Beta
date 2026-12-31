package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
public final class d8f {
    public final int a;
    public final qq4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public d8f(int i, qq4 qq4Var) {
        this.a = i;
        this.b = qq4Var;
    }

    public final int a() {
        qq4 qq4Var = this.b;
        if (rj7.i(qq4Var.t)) {
            int i = qq4Var.P;
            if (i != -1) {
                return i;
            }
            return 48000;
        }
        return 90000;
    }
}
