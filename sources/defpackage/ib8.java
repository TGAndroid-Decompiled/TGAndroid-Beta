package defpackage;
public final class ib8 implements jr7 {
    public final int a;
    public final shc b;
    public final jr7[] c;

    public ib8(int i, shc shcVar, jr7[] jr7VarArr) {
        this.a = i;
        this.b = shcVar;
        this.c = jr7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                shc shcVar = this.b;
                if (shcVar != null) {
                    shcVar.a(iArr);
                }
                nr7.e().n(this.c[0], i3);
            }
        }
    }
}
