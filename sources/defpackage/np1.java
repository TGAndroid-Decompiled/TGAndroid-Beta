package defpackage;
public final class np1 implements gy2 {
    public final byte a;
    public final rx1 b;

    public np1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                rx1 rx1Var = this.b;
                if (intValue == 0) {
                    rx1Var.E1 = 0;
                    rx1Var.Cd(true);
                    rx1Var.getMessagesController().G3(rx1Var.q6, rx1Var.c());
                    return;
                }
                rx1Var.Cd(true);
                rx1Var.l(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                rx1 rx1Var2 = this.b;
                if (intValue2 == 0) {
                    rx1Var2.F1 = 0;
                    rx1Var2.Bd(true);
                    rx1Var2.getMessagesController().F3(rx1Var2.q6, rx1Var2.c());
                    return;
                }
                int i = rx1Var2.F1 - 1;
                rx1Var2.F1 = i;
                if (i <= 0) {
                    rx1Var2.getMessagesController().F3(rx1Var2.q6, rx1Var2.c());
                }
                rx1Var2.Bd(true);
                rx1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                rx1 rx1Var3 = this.b;
                rx1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    rx1Var3.X6();
                    return;
                }
                return;
        }
    }
}
