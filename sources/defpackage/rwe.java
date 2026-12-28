package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
public final class rwe {
    public final int a;
    public final dt4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public rwe(int i, dt4 dt4Var) {
        this.a = i;
        this.b = dt4Var;
    }

    public final int a() {
        dt4 dt4Var = this.b;
        if (sm7.i(dt4Var.t)) {
            int i = dt4Var.P;
            if (i != -1) {
                return i;
            }
            return 48000;
        }
        return 90000;
    }
}
