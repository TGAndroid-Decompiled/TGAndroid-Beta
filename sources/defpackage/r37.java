package defpackage;

import android.util.Pair;
public final class r37 implements Runnable {
    public final byte a;
    public final u37 b;
    public final Pair c;
    public final ax6 d;

    public r37(u37 u37Var, Pair pair, ax6 ax6Var, byte b) {
        this.a = b;
        this.b = u37Var;
        this.c = pair;
        this.d = ax6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax6 ax6Var = this.d;
        Pair pair = this.c;
        u37 u37Var = this.b;
        switch (b) {
            case 0:
                ua3 ua3Var = u37Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                k37 k37Var = (k37) pair.second;
                k37Var.getClass();
                ua3Var.c(intValue, k37Var, ax6Var);
                return;
            default:
                u37Var.b.i.b(((Integer) pair.first).intValue(), (k37) pair.second, ax6Var);
                return;
        }
    }
}
