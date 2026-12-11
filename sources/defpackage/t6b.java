package defpackage;
public final class t6b implements nu7 {
    public final boolean[] a;
    public final vy0[] b;

    public t6b(boolean[] zArr, vy0[] vy0VarArr) {
        this.a = zArr;
        this.b = vy0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vy0 vy0Var;
        if (i == ru7.D3 && this.a[0] && (vy0Var = this.b[0]) != null) {
            vy0Var.dismiss();
        }
    }
}
