package defpackage;
public final class rp1 implements my2 {
    public final byte a;
    public final wx1 b;

    public rp1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                wx1 wx1Var = this.b;
                if (intValue == 0) {
                    wx1Var.E1 = 0;
                    wx1Var.yd(true);
                    wx1Var.getMessagesController().G3(wx1Var.p6, wx1Var.c());
                    return;
                }
                wx1Var.yd(true);
                wx1Var.l(num.intValue(), 0, false, 0, true, 0);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                wx1 wx1Var2 = this.b;
                if (intValue2 == 0) {
                    wx1Var2.F1 = 0;
                    wx1Var2.xd(true);
                    wx1Var2.getMessagesController().F3(wx1Var2.p6, wx1Var2.c());
                    return;
                }
                int i = wx1Var2.F1 - 1;
                wx1Var2.F1 = i;
                if (i <= 0) {
                    wx1Var2.getMessagesController().F3(wx1Var2.p6, wx1Var2.c());
                }
                wx1Var2.xd(true);
                wx1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                wx1 wx1Var3 = this.b;
                wx1Var3.B7 = booleanValue;
                if (!booleanValue) {
                    wx1Var3.U6();
                    return;
                }
                return;
        }
    }
}
