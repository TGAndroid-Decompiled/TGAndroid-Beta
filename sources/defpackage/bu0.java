package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bu0 implements r18 {
    public final long a;
    public final r18[] b;
    public final int c;
    public final yt0 d;

    public bu0(long j, r18[] r18VarArr, int i, yt0 yt0Var) {
        this.a = j;
        this.b = r18VarArr;
        this.c = i;
        this.d = yt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cu6 cu6Var;
        int i3 = v18.y0;
        if (i == i3 && (cu6Var = (cu6) objArr[0]) != null) {
            long j = this.a;
            if (cu6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) cu6Var.f(j);
                r18[] r18VarArr = this.b;
                if (r18VarArr[0] != null) {
                    v18.f(this.c).n(r18VarArr[0], i3);
                    r18VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
