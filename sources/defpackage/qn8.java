package defpackage;
public final class qn8 implements a38 {
    public final int a;
    public final qhe b;
    public final a38[] c;

    public qn8(int i, qhe qheVar, a38[] a38VarArr) {
        this.a = i;
        this.b = qheVar;
        this.c = a38VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                qhe qheVar = this.b;
                if (qheVar != null) {
                    qheVar.a(iArr);
                }
                e38.e().n(this.c[0], i3);
            }
        }
    }
}
