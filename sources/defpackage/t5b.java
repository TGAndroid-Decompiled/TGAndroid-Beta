package defpackage;
public final class t5b implements nt7 {
    public final boolean[] a;
    public final ly0[] b;

    public t5b(boolean[] zArr, ly0[] ly0VarArr) {
        this.a = zArr;
        this.b = ly0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ly0 ly0Var;
        if (i == rt7.D3 && this.a[0] && (ly0Var = this.b[0]) != null) {
            ly0Var.dismiss();
        }
    }
}
