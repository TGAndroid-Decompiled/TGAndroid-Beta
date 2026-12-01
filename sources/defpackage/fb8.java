package defpackage;
public final class fb8 implements gr7 {
    public final int a;
    public final phc b;
    public final gr7[] c;

    public fb8(int i, phc phcVar, gr7[] gr7VarArr) {
        this.a = i;
        this.b = phcVar;
        this.c = gr7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                phc phcVar = this.b;
                if (phcVar != null) {
                    phcVar.a(iArr);
                }
                kr7.e().n(this.c[0], i3);
            }
        }
    }
}
