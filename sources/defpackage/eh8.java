package defpackage;
public final class eh8 implements ax7 {
    public final int a;
    public final ubf b;
    public final ax7[] c;

    public eh8(int i, ubf ubfVar, ax7[] ax7VarArr) {
        this.a = i;
        this.b = ubfVar;
        this.c = ax7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                ubf ubfVar = this.b;
                if (ubfVar != null) {
                    ubfVar.a(iArr);
                }
                ex7.e().n(this.c[0], i3);
            }
        }
    }
}
