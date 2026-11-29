package defpackage;
public final class j1b implements kp7 {
    public final boolean[] a;
    public final my0[] b;

    public j1b(boolean[] zArr, my0[] my0VarArr) {
        this.a = zArr;
        this.b = my0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        my0 my0Var;
        if (i == op7.B3 && this.a[0] && (my0Var = this.b[0]) != null) {
            my0Var.dismiss();
        }
    }
}
