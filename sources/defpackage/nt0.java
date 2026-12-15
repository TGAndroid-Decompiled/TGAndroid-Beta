package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt0 implements ov7 {
    public final long a;
    public final ov7[] b;
    public final int c;
    public final kt0 d;

    public nt0(long j, ov7[] ov7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = ov7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo6 uo6Var;
        int i3 = sv7.y0;
        if (i == i3 && (uo6Var = (uo6) objArr[0]) != null) {
            long j = this.a;
            if (uo6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) uo6Var.f(j);
                ov7[] ov7VarArr = this.b;
                if (ov7VarArr[0] != null) {
                    sv7.f(this.c).n(ov7VarArr[0], i3);
                    ov7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
