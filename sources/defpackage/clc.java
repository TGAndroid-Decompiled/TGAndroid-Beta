package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
public final class clc {
    public final int a;
    public final gx4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public clc(int i, gx4 gx4Var) {
        this.a = i;
        this.b = gx4Var;
    }

    public final int a() {
        gx4 gx4Var = this.b;
        if (lt7.i(gx4Var.t)) {
            int i = gx4Var.P;
            if (i != -1) {
                return i;
            }
            return 48000;
        }
        return 90000;
    }
}
