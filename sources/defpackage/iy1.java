package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iy1 {
    public vt1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(fi7 fi7Var) {
        if (fi7Var != null) {
            if (fi7Var.i1() != this.b) {
                TLRPC.Message message = this.d;
                if (message == null || fi7Var.k != message) {
                    if (this.c != 0 && fi7Var.g1() == this.c) {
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

    public final void c(fi7 fi7Var) {
        b(fi7Var.i1(), fi7Var.g1());
        this.d = fi7Var.k;
    }
}
