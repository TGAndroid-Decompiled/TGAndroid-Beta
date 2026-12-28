package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hw1 {
    public cs1 a;
    public int b;
    public long c;
    public TLRPC.Message d;
    public int e;
    public boolean f;

    public final boolean a(xa7 xa7Var) {
        if (xa7Var != null) {
            if (xa7Var.j1() != this.b) {
                TLRPC.Message message = this.d;
                if (message == null || xa7Var.k != message) {
                    if (this.c != 0 && xa7Var.h1() == this.c) {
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

    public final void c(xa7 xa7Var) {
        b(xa7Var.j1(), xa7Var.h1());
        this.d = xa7Var.k;
    }
}
