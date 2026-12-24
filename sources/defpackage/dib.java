package defpackage;
public final class dib implements f38 {
    public final boolean[] a;
    public final i01[] b;

    public dib(boolean[] zArr, i01[] i01VarArr) {
        this.a = zArr;
        this.b = i01VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i01 i01Var;
        if (i == j38.G3 && this.a[0] && (i01Var = this.b[0]) != null) {
            i01Var.dismiss();
        }
    }
}
