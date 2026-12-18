package defpackage;
public final class vo1 implements lx2 {
    public final byte a;
    public final zw1 b;

    public vo1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                zw1 zw1Var = this.b;
                if (intValue == 0) {
                    zw1Var.D1 = 0;
                    zw1Var.rd(true);
                    zw1Var.getMessagesController().B3(zw1Var.o6, zw1Var.c());
                    return;
                }
                zw1Var.rd(true);
                zw1Var.l(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                zw1 zw1Var2 = this.b;
                if (intValue2 == 0) {
                    zw1Var2.E1 = 0;
                    zw1Var2.qd(true);
                    zw1Var2.getMessagesController().A3(zw1Var2.o6, zw1Var2.c());
                    return;
                }
                int i = zw1Var2.E1 - 1;
                zw1Var2.E1 = i;
                if (i <= 0) {
                    zw1Var2.getMessagesController().A3(zw1Var2.o6, zw1Var2.c());
                }
                zw1Var2.qd(true);
                zw1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zw1 zw1Var3 = this.b;
                zw1Var3.A7 = booleanValue;
                if (!booleanValue) {
                    zw1Var3.T6();
                    return;
                }
                return;
        }
    }
}
