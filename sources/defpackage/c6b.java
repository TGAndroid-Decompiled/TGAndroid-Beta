package defpackage;
public final class c6b implements ut7 {
    public final boolean[] a;
    public final qy0[] b;

    public c6b(boolean[] zArr, qy0[] qy0VarArr) {
        this.a = zArr;
        this.b = qy0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qy0 qy0Var;
        if (i == yt7.D3 && this.a[0] && (qy0Var = this.b[0]) != null) {
            qy0Var.dismiss();
        }
    }
}
