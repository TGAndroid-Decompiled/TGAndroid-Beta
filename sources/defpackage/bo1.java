package defpackage;
public final class bo1 implements tv2 {
    public final byte a;
    public final hw1 b;

    public bo1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                hw1 hw1Var = this.b;
                if (intValue == 0) {
                    hw1Var.A1 = 0;
                    hw1Var.md(true);
                    hw1Var.getMessagesController().B3(hw1Var.l6, hw1Var.c());
                    return;
                }
                hw1Var.md(true);
                hw1Var.k(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                hw1 hw1Var2 = this.b;
                if (intValue2 == 0) {
                    hw1Var2.B1 = 0;
                    hw1Var2.ld(true);
                    hw1Var2.getMessagesController().A3(hw1Var2.l6, hw1Var2.c());
                    return;
                }
                int i = hw1Var2.B1 - 1;
                hw1Var2.B1 = i;
                if (i <= 0) {
                    hw1Var2.getMessagesController().A3(hw1Var2.l6, hw1Var2.c());
                }
                hw1Var2.ld(true);
                hw1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                hw1 hw1Var3 = this.b;
                hw1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    hw1Var3.O6();
                    return;
                }
                return;
        }
    }
}
