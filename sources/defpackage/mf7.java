package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class mf7 {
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

    public mf7() {
        int i = q;
        q = i + 1;
        this.o = i;
    }

    public final boolean a(l5 l5Var, long j) {
        qub qubVar = (qub) gg7.w1(l5Var.a).W.f(j);
        if (qubVar == null) {
            return false;
        }
        return b(l5Var, j, qubVar, false);
    }

    public final boolean b(defpackage.l5 r10, long r11, defpackage.qub r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf7.b(l5, long, qub, boolean):boolean");
    }

    public final boolean c() {
        int i = this.g;
        int i2 = gg7.A5;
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
            int i2 = gg7.A5;
            if ((i & 1024) > 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
