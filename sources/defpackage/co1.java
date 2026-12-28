package defpackage;
public final class co1 implements ov2 {
    public final byte a;
    public final yv1 b;

    public co1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                yv1 yv1Var = this.b;
                if (intValue == 0) {
                    yv1Var.E1 = 0;
                    yv1Var.Cd(true);
                    yv1Var.getMessagesController().G3(yv1Var.q6, yv1Var.b());
                    return;
                }
                yv1Var.Cd(true);
                yv1Var.l(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                yv1 yv1Var2 = this.b;
                if (intValue2 == 0) {
                    yv1Var2.F1 = 0;
                    yv1Var2.Bd(true);
                    yv1Var2.getMessagesController().F3(yv1Var2.q6, yv1Var2.b());
                    return;
                }
                int i = yv1Var2.F1 - 1;
                yv1Var2.F1 = i;
                if (i <= 0) {
                    yv1Var2.getMessagesController().F3(yv1Var2.q6, yv1Var2.b());
                }
                yv1Var2.Bd(true);
                yv1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yv1 yv1Var3 = this.b;
                yv1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    yv1Var3.X6();
                    return;
                }
                return;
        }
    }
}
