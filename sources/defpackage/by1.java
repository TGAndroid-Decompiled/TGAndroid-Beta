package defpackage;

import org.telegram.tgnet.TLRPC;
public final class by1 {
    public pt1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(vh7 vh7Var) {
        if (vh7Var != null) {
            if (vh7Var.i1() != this.b) {
                TLRPC.Message message = this.d;
                if (message == null || vh7Var.k != message) {
                    if (this.c != 0 && vh7Var.g1() == this.c) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final boolean b(int i, long j) {
        this.d = null;
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i == 0) {
            this.f = false;
            return true;
        }
        return true;
    }

    public final void c(vh7 vh7Var) {
        b(vh7Var.i1(), vh7Var.g1());
        this.d = vh7Var.k;
    }
}
