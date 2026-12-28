package defpackage;
public final class mf8 implements uv7 {
    public final int a;
    public final d8f b;
    public final uv7[] c;

    public mf8(int i, d8f d8fVar, uv7[] uv7VarArr) {
        this.a = i;
        this.b = d8fVar;
        this.c = uv7VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                d8f d8fVar = this.b;
                if (d8fVar != null) {
                    d8fVar.a(iArr);
                }
                yv7.e().n(this.c[0], i3);
            }
        }
    }
}
