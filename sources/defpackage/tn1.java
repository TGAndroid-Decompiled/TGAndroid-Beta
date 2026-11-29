package defpackage;
public final class tn1 implements uu2 {
    public final byte a;
    public final zv1 b;

    public tn1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                zv1 zv1Var = this.b;
                if (intValue == 0) {
                    zv1Var.A1 = 0;
                    zv1Var.kd(true);
                    zv1Var.getMessagesController().C3(zv1Var.l6, zv1Var.c());
                    return;
                }
                zv1Var.kd(true);
                zv1Var.J(num.intValue(), 0, 0, 0, false, true);
                return;
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                zv1 zv1Var2 = this.b;
                if (intValue2 == 0) {
                    zv1Var2.B1 = 0;
                    zv1Var2.jd(true);
                    zv1Var2.getMessagesController().B3(zv1Var2.l6, zv1Var2.c());
                    return;
                }
                int i = zv1Var2.B1 - 1;
                zv1Var2.B1 = i;
                if (i <= 0) {
                    zv1Var2.getMessagesController().B3(zv1Var2.l6, zv1Var2.c());
                }
                zv1Var2.jd(true);
                zv1Var2.J(num2.intValue(), 0, 0, 0, false, true);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zv1 zv1Var3 = this.b;
                zv1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    zv1Var3.N6();
                    return;
                }
                return;
        }
    }
}
