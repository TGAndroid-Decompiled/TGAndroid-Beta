package defpackage;
public final class fab implements tw7 {
    public final boolean[] a;
    public final ry0[] b;

    public fab(boolean[] zArr, ry0[] ry0VarArr) {
        this.a = zArr;
        this.b = ry0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ry0 ry0Var;
        if (i == xw7.G3 && this.a[0] && (ry0Var = this.b[0]) != null) {
            ry0Var.dismiss();
        }
    }
}
