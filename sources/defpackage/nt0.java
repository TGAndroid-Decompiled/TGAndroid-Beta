package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt0 implements qv7 {
    public final long a;
    public final qv7[] b;
    public final int c;
    public final kt0 d;

    public nt0(long j, qv7[] qv7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = qv7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wo6 wo6Var;
        int i3 = uv7.y0;
        if (i == i3 && (wo6Var = (wo6) objArr[0]) != null) {
            long j = this.a;
            if (wo6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) wo6Var.f(j);
                qv7[] qv7VarArr = this.b;
                if (qv7VarArr[0] != null) {
                    uv7.f(this.c).n(qv7VarArr[0], i3);
                    qv7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
