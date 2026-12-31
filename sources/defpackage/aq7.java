package defpackage;
public final class aq7 implements Runnable {
    public final byte a;
    public final rq7 b;
    public final sq7 c;

    public aq7(rq7 rq7Var, sq7 sq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
        this.c = sq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sq7 sq7Var = this.c;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.E0(sq7Var.g);
                return;
            case 1:
                rq7Var.E0(sq7Var.h);
                return;
            case 2:
                rq7Var.E0(sq7Var.d);
                return;
            default:
                rq7Var.getClass();
                if (!sq7Var.j) {
                    sq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        mq7 mq7Var = rq7Var.b[i].h;
                        if (mq7Var != null) {
                            mq7Var.j3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
