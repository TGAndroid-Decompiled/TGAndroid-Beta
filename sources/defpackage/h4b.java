package defpackage;
public final class h4b implements as7 {
    public final boolean[] a;
    public final ky0[] b;

    public h4b(boolean[] zArr, ky0[] ky0VarArr) {
        this.a = zArr;
        this.b = ky0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ky0 ky0Var;
        if (i == es7.B3 && this.a[0] && (ky0Var = this.b[0]) != null) {
            ky0Var.dismiss();
        }
    }
}
