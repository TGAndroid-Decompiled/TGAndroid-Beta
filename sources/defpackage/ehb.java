package defpackage;
public final class ehb implements r28 {
    public final boolean[] a;
    public final h01[] b;

    public ehb(boolean[] zArr, h01[] h01VarArr) {
        this.a = zArr;
        this.b = h01VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h01 h01Var;
        if (i == v28.G3 && this.a[0] && (h01Var = this.b[0]) != null) {
            h01Var.dismiss();
        }
    }
}
