package defpackage;
public final class jb8 implements kr7 {
    public final int a;
    public final vhc b;
    public final kr7[] c;

    public jb8(int i, vhc vhcVar, kr7[] kr7VarArr) {
        this.a = i;
        this.b = vhcVar;
        this.c = kr7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                vhc vhcVar = this.b;
                if (vhcVar != null) {
                    vhcVar.a(iArr);
                }
                or7.e().n(this.c[0], i3);
            }
        }
    }
}
