package defpackage;
public final class h4b implements as7 {
    public final boolean[] a;
    public final ly0[] b;

    public h4b(boolean[] zArr, ly0[] ly0VarArr) {
        this.a = zArr;
        this.b = ly0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ly0 ly0Var;
        if (i == es7.B3 && this.a[0] && (ly0Var = this.b[0]) != null) {
            ly0Var.dismiss();
        }
    }
}
