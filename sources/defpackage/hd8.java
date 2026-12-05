package defpackage;
public final class hd8 implements nt7 {
    public final int a;
    public final fkc b;
    public final nt7[] c;

    public hd8(int i, fkc fkcVar, nt7[] nt7VarArr) {
        this.a = i;
        this.b = fkcVar;
        this.c = nt7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                fkc fkcVar = this.b;
                if (fkcVar != null) {
                    fkcVar.a(iArr);
                }
                rt7.e().n(this.c[0], i3);
            }
        }
    }
}
