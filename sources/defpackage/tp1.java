package defpackage;
public final class tp1 implements oy2 {
    public final byte a;
    public final yx1 b;

    public tp1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                yx1 yx1Var = this.b;
                if (intValue == 0) {
                    yx1Var.E1 = 0;
                    yx1Var.xd(true);
                    yx1Var.getMessagesController().F3(yx1Var.p6, yx1Var.c());
                    return;
                }
                yx1Var.xd(true);
                yx1Var.l(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                yx1 yx1Var2 = this.b;
                if (intValue2 == 0) {
                    yx1Var2.F1 = 0;
                    yx1Var2.wd(true);
                    yx1Var2.getMessagesController().E3(yx1Var2.p6, yx1Var2.c());
                    return;
                }
                int i = yx1Var2.F1 - 1;
                yx1Var2.F1 = i;
                if (i <= 0) {
                    yx1Var2.getMessagesController().E3(yx1Var2.p6, yx1Var2.c());
                }
                yx1Var2.wd(true);
                yx1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yx1 yx1Var3 = this.b;
                yx1Var3.B7 = booleanValue;
                if (!booleanValue) {
                    yx1Var3.U6();
                    return;
                }
                return;
        }
    }
}
