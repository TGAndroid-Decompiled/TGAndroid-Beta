package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qs0 implements gr7 {
    public final long a;
    public final gr7[] b;
    public final int c;
    public final ns0 d;

    public qs0(long j, gr7[] gr7VarArr, int i, ns0 ns0Var) {
        this.a = j;
        this.b = gr7VarArr;
        this.c = i;
        this.d = ns0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fl6 fl6Var;
        int i3 = kr7.w0;
        if (i == i3 && (fl6Var = (fl6) objArr[0]) != null) {
            long j = this.a;
            if (fl6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) fl6Var.f(j);
                gr7[] gr7VarArr = this.b;
                if (gr7VarArr[0] != null) {
                    kr7.f(this.c).n(gr7VarArr[0], i3);
                    gr7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
