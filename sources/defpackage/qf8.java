package defpackage;
public final class qf8 implements ov7 {
    public final int a;
    public final zmc b;
    public final ov7[] c;

    public qf8(int i, zmc zmcVar, ov7[] ov7VarArr) {
        this.a = i;
        this.b = zmcVar;
        this.c = ov7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                zmc zmcVar = this.b;
                if (zmcVar != null) {
                    zmcVar.a(iArr);
                }
                sv7.e().n(this.c[0], i3);
            }
        }
    }
}
