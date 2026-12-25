package defpackage;
public final class um8 implements r28 {
    public final int a;
    public final cxc b;
    public final r28[] c;

    public um8(int i, cxc cxcVar, r28[] r28VarArr) {
        this.a = i;
        this.b = cxcVar;
        this.c = r28VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                cxc cxcVar = this.b;
                if (cxcVar != null) {
                    cxcVar.a(iArr);
                }
                v28.e().n(this.c[0], i3);
            }
        }
    }
}
