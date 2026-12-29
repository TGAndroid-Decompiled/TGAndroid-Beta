package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hw1 {
    public es1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(dc7 dc7Var) {
        if (dc7Var != null) {
            if (dc7Var.j1() != this.b) {
                TLRPC.Message message = this.d;
                if (message == null || dc7Var.k != message) {
                    if (this.c != 0 && dc7Var.h1() == this.c) {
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

    public final void c(dc7 dc7Var) {
        b(dc7Var.j1(), dc7Var.h1());
        this.d = dc7Var.k;
    }
}
