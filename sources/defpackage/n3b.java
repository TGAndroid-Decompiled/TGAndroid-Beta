package defpackage;
public final class n3b implements jr7 {
    public final boolean[] a;
    public final yx0[] b;

    public n3b(boolean[] zArr, yx0[] yx0VarArr) {
        this.a = zArr;
        this.b = yx0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yx0 yx0Var;
        if (i == nr7.B3 && this.a[0] && (yx0Var = this.b[0]) != null) {
            yx0Var.dismiss();
        }
    }
}
