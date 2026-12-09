package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt0 implements zu7 {
    public final long a;
    public final zu7[] b;
    public final int c;
    public final kt0 d;

    public nt0(long j, zu7[] zu7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = zu7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wn6 wn6Var;
        int i3 = dv7.y0;
        if (i == i3 && (wn6Var = (wn6) objArr[0]) != null) {
            long j = this.a;
            if (wn6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) wn6Var.f(j);
                zu7[] zu7VarArr = this.b;
                if (zu7VarArr[0] != null) {
                    dv7.f(this.c).n(zu7VarArr[0], i3);
                    zu7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
