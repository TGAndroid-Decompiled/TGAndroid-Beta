package defpackage;
public final class pb5 implements rjf {
    public final byte a;
    public final rd5 b;

    public pb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        g8d g8dVar = (g8d) obj;
        jxb jxbVar = (jxb) obj2;
        switch (b) {
            case 0:
                if (g8dVar != null) {
                    gg7.w1(rd5Var.m1.a).d4(g8dVar, false);
                } else {
                    rd5Var.getClass();
                }
                pm.h3(new ib5(rd5Var, (byte) 10));
                return;
            default:
                if (g8dVar != null) {
                    gg7.w1(rd5Var.m1.a).d4(g8dVar, false);
                    return;
                }
                return;
        }
    }
}
