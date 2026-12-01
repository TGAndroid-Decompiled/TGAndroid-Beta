package defpackage;
public final class hn1 implements su2 {
    public final byte a;
    public final ov1 b;

    public hn1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                ov1 ov1Var = this.b;
                if (intValue == 0) {
                    ov1Var.A1 = 0;
                    ov1Var.id(true);
                    ov1Var.getMessagesController().B3(ov1Var.l6, ov1Var.c());
                    return;
                }
                ov1Var.id(true);
                ov1Var.K(num.intValue(), 0, 0, 0, false, true);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                ov1 ov1Var2 = this.b;
                if (intValue2 == 0) {
                    ov1Var2.B1 = 0;
                    ov1Var2.hd(true);
                    ov1Var2.getMessagesController().A3(ov1Var2.l6, ov1Var2.c());
                    return;
                }
                int i = ov1Var2.B1 - 1;
                ov1Var2.B1 = i;
                if (i <= 0) {
                    ov1Var2.getMessagesController().A3(ov1Var2.l6, ov1Var2.c());
                }
                ov1Var2.hd(true);
                ov1Var2.K(num2.intValue(), 0, 0, 0, false, true);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ov1 ov1Var3 = this.b;
                ov1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    ov1Var3.N6();
                    return;
                }
                return;
        }
    }
}
