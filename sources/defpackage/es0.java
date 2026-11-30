package defpackage;

import org.telegram.tgnet.TLRPC;
public final class es0 implements ap7 {
    public final long a;
    public final ap7[] b;
    public final int c;
    public final bs0 d;

    public es0(long j, ap7[] ap7VarArr, int i, bs0 bs0Var) {
        this.a = j;
        this.b = ap7VarArr;
        this.c = i;
        this.d = bs0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ej6 ej6Var;
        int i3 = ep7.w0;
        if (i == i3 && (ej6Var = (ej6) objArr[0]) != null) {
            long j = this.a;
            if (ej6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ej6Var.f(j);
                ap7[] ap7VarArr = this.b;
                if (ap7VarArr[0] != null) {
                    ep7.f(this.c).n(ap7VarArr[0], i3);
                    ap7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
