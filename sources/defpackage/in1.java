package defpackage;
public final class in1 implements au2 {
    public final byte a;
    public final wu1 b;

    public in1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                wu1 wu1Var = this.b;
                if (intValue == 0) {
                    wu1Var.E1 = 0;
                    wu1Var.Ed(true);
                    wu1Var.getMessagesController().E3(wu1Var.q6, wu1Var.b());
                    return;
                }
                wu1Var.Ed(true);
                wu1Var.k(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                wu1 wu1Var2 = this.b;
                if (intValue2 == 0) {
                    wu1Var2.F1 = 0;
                    wu1Var2.Dd(true);
                    wu1Var2.getMessagesController().D3(wu1Var2.q6, wu1Var2.b());
                    return;
                }
                int i = wu1Var2.F1 - 1;
                wu1Var2.F1 = i;
                if (i <= 0) {
                    wu1Var2.getMessagesController().D3(wu1Var2.q6, wu1Var2.b());
                }
                wu1Var2.Dd(true);
                wu1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                wu1 wu1Var3 = this.b;
                wu1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    wu1Var3.X6();
                    return;
                }
                return;
        }
    }
}
