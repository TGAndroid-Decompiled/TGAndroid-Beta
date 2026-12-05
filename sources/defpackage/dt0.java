package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dt0 implements nt7 {
    public final long a;
    public final nt7[] b;
    public final int c;
    public final at0 d;

    public dt0(long j, nt7[] nt7VarArr, int i, at0 at0Var) {
        this.a = j;
        this.b = nt7VarArr;
        this.c = i;
        this.d = at0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lm6 lm6Var;
        int i3 = rt7.y0;
        if (i == i3 && (lm6Var = (lm6) objArr[0]) != null) {
            long j = this.a;
            if (lm6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) lm6Var.f(j);
                nt7[] nt7VarArr = this.b;
                if (nt7VarArr[0] != null) {
                    rt7.f(this.c).n(nt7VarArr[0], i3);
                    nt7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
