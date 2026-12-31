package defpackage;
public final class ic8 implements ss7 {
    public final int a;
    public final yjf b;
    public final ss7[] c;

    public ic8(int i, yjf yjfVar, ss7[] ss7VarArr) {
        this.a = i;
        this.b = yjfVar;
        this.c = ss7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                yjf yjfVar = this.b;
                if (yjfVar != null) {
                    yjfVar.a(iArr);
                }
                ws7.e().n(this.c[0], i3);
            }
        }
    }
}
