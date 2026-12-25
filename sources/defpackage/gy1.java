package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gy1 {
    public tt1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(qh7 qh7Var) {
        if (qh7Var != null) {
            if (qh7Var.i1() != this.b) {
                TLRPC.Message message = this.d;
                if (message == null || qh7Var.k != message) {
                    if (this.c != 0 && qh7Var.g1() == this.c) {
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

    public final void c(qh7 qh7Var) {
        b(qh7Var.i1(), qh7Var.g1());
        this.d = qh7Var.k;
    }
}
