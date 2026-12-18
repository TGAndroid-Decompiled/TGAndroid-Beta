package defpackage;
public final class fgb implements r18 {
    public final boolean[] a;
    public final jz0[] b;

    public fgb(boolean[] zArr, jz0[] jz0VarArr) {
        this.a = zArr;
        this.b = jz0VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jz0 jz0Var;
        if (i == v18.D3 && this.a[0] && (jz0Var = this.b[0]) != null) {
            jz0Var.dismiss();
        }
    }
}
