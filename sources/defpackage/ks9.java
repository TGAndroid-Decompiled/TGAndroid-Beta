package defpackage;
public final class ks9 implements Runnable {
    public final byte a;
    public final at9 b;
    public final ws9 c;

    public ks9(at9 at9Var, ws9 ws9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = at9Var;
        this.c = ws9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                ws9 ws9Var = this.c;
                ((eob) at9Var.e).c(ws9Var.a);
                return;
            case 1:
                at9 at9Var2 = this.b;
                ws9 ws9Var2 = this.c;
                ((eob) at9Var2.e).c(ws9Var2.a);
                return;
            default:
                at9 at9Var3 = this.b;
                ws9 ws9Var3 = this.c;
                xs9 xs9Var = at9Var3.e;
                long j = ws9Var3.a;
                eob eobVar = (eob) xs9Var;
                synchronized (eobVar) {
                    eobVar.c(j);
                }
                return;
        }
    }

    public ks9(at9 at9Var, ws9 ws9Var, int i, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = ws9Var;
    }
}
