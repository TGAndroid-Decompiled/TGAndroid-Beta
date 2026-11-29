package defpackage;
public final class sx4 implements Runnable {
    public final byte a;
    public final ay4 b;

    public sx4(ay4 ay4Var, byte b) {
        this.a = b;
        this.b = ay4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ay4 ay4Var = this.b;
        switch (b) {
            case 0:
                d6d d6dVar = ay4Var.q1;
                db2 db2Var = ay4Var.p1;
                if (db2Var != null) {
                    db2Var.d();
                }
                yx4 yx4Var = ay4Var.B1;
                if (yx4Var != null) {
                    yx4Var.setTranslationY(-d6dVar.d());
                }
                jo joVar = ay4Var.v1;
                if (joVar != null) {
                    joVar.setTranslationY(-d6dVar.d());
                }
                ay4Var.E0();
                return;
            case 1:
                ay4Var.B1.performClick();
                return;
            case 2:
                ay4Var.r1.r1();
                return;
            default:
                ay4Var.dismiss();
                return;
        }
    }
}
