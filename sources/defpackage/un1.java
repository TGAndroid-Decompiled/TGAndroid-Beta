package defpackage;
public final class un1 implements lv2 {
    public final byte a;
    public final bw1 b;

    public un1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                bw1 bw1Var = this.b;
                if (intValue == 0) {
                    bw1Var.A1 = 0;
                    bw1Var.jd(true);
                    bw1Var.getMessagesController().A3(bw1Var.l6, bw1Var.c());
                    return;
                }
                bw1Var.jd(true);
                bw1Var.k(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                bw1 bw1Var2 = this.b;
                if (intValue2 == 0) {
                    bw1Var2.B1 = 0;
                    bw1Var2.id(true);
                    bw1Var2.getMessagesController().z3(bw1Var2.l6, bw1Var2.c());
                    return;
                }
                int i = bw1Var2.B1 - 1;
                bw1Var2.B1 = i;
                if (i <= 0) {
                    bw1Var2.getMessagesController().z3(bw1Var2.l6, bw1Var2.c());
                }
                bw1Var2.id(true);
                bw1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                bw1 bw1Var3 = this.b;
                bw1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    bw1Var3.N6();
                    return;
                }
                return;
        }
    }
}
