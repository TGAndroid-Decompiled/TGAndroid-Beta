package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class sj7 {
    public static int q = 10;
    public int a;
    public String b;
    public int d;
    public volatile int e;
    public int f;
    public int g;
    public int m;
    public boolean n;
    public final int o;
    public boolean p;
    public ArrayList c = new ArrayList();
    public ArrayList h = new ArrayList();
    public ArrayList i = new ArrayList();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public sj7() {
        int i = q;
        q = i + 1;
        this.o = i;
    }

    public final boolean a(j5 j5Var, long j) {
        g0c g0cVar = (g0c) mk7.w1(j5Var.a).W.f(j);
        if (g0cVar == null) {
            return false;
        }
        return b(j5Var, j, g0cVar, false);
    }

    public final boolean b(defpackage.j5 r10, long r11, defpackage.g0c r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj7.b(j5, long, g0c, boolean):boolean");
    }

    public final boolean c() {
        int i = this.g;
        int i2 = mk7.A5;
        if ((i & 512) > 0) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (c()) {
            int i = this.g;
            int i2 = mk7.A5;
            if ((i & 1024) > 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
