package defpackage;
public final class vm1 implements yt2 {
    public final byte a;
    public final cv1 b;

    public vm1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                cv1 cv1Var = this.b;
                if (intValue == 0) {
                    cv1Var.A1 = 0;
                    cv1Var.id(true);
                    cv1Var.getMessagesController().B3(cv1Var.l6, cv1Var.c());
                    return;
                }
                cv1Var.id(true);
                cv1Var.I(num.intValue(), 0, 0, 0, false, true);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                cv1 cv1Var2 = this.b;
                if (intValue2 == 0) {
                    cv1Var2.B1 = 0;
                    cv1Var2.hd(true);
                    cv1Var2.getMessagesController().A3(cv1Var2.l6, cv1Var2.c());
                    return;
                }
                int i = cv1Var2.B1 - 1;
                cv1Var2.B1 = i;
                if (i <= 0) {
                    cv1Var2.getMessagesController().A3(cv1Var2.l6, cv1Var2.c());
                }
                cv1Var2.hd(true);
                cv1Var2.I(num2.intValue(), 0, 0, 0, false, true);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                cv1 cv1Var3 = this.b;
                cv1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    cv1Var3.M6();
                    return;
                }
                return;
        }
    }
}
