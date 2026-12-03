package defpackage;
public final class vn1 implements mv2 {
    public final byte a;
    public final cw1 b;

    public vn1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                cw1 cw1Var = this.b;
                if (intValue == 0) {
                    cw1Var.A1 = 0;
                    cw1Var.jd(true);
                    cw1Var.getMessagesController().B3(cw1Var.l6, cw1Var.c());
                    return;
                }
                cw1Var.jd(true);
                cw1Var.k(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                cw1 cw1Var2 = this.b;
                if (intValue2 == 0) {
                    cw1Var2.B1 = 0;
                    cw1Var2.id(true);
                    cw1Var2.getMessagesController().A3(cw1Var2.l6, cw1Var2.c());
                    return;
                }
                int i = cw1Var2.B1 - 1;
                cw1Var2.B1 = i;
                if (i <= 0) {
                    cw1Var2.getMessagesController().A3(cw1Var2.l6, cw1Var2.c());
                }
                cw1Var2.id(true);
                cw1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                cw1 cw1Var3 = this.b;
                cw1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    cw1Var3.N6();
                    return;
                }
                return;
        }
    }
}
