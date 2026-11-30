package defpackage;

import org.telegram.tgnet.TLRPC;
public final class es0 implements hq7 {
    public final long a;
    public final hq7[] b;
    public final int c;
    public final bs0 d;

    public es0(long j, hq7[] hq7VarArr, int i, bs0 bs0Var) {
        this.a = j;
        this.b = hq7VarArr;
        this.c = i;
        this.d = bs0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ik6 ik6Var;
        int i3 = lq7.w0;
        if (i == i3 && (ik6Var = (ik6) objArr[0]) != null) {
            long j = this.a;
            if (ik6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ik6Var.f(j);
                hq7[] hq7VarArr = this.b;
                if (hq7VarArr[0] != null) {
                    lq7.f(this.c).n(hq7VarArr[0], i3);
                    hq7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
