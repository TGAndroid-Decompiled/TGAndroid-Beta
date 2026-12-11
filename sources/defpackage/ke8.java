package defpackage;
public final class ke8 implements nu7 {
    public final int a;
    public final xkc b;
    public final nu7[] c;

    public ke8(int i, xkc xkcVar, nu7[] nu7VarArr) {
        this.a = i;
        this.b = xkcVar;
        this.c = nu7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                xkc xkcVar = this.b;
                if (xkcVar != null) {
                    xkcVar.a(iArr);
                }
                ru7.e().n(this.c[0], i3);
            }
        }
    }
}
