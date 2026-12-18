package defpackage;
public final class im8 implements r18 {
    public final int a;
    public final yvc b;
    public final r18[] c;

    public im8(int i, yvc yvcVar, r18[] r18VarArr) {
        this.a = i;
        this.b = yvcVar;
        this.c = r18VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                yvc yvcVar = this.b;
                if (yvcVar != null) {
                    yvcVar.a(iArr);
                }
                v18.e().n(this.c[0], i3);
            }
        }
    }
}
