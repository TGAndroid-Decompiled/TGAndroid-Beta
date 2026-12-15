package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt0 implements nv7 {
    public final long a;
    public final nv7[] b;
    public final int c;
    public final kt0 d;

    public nt0(long j, nv7[] nv7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = nv7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        to6 to6Var;
        int i3 = rv7.y0;
        if (i == i3 && (to6Var = (to6) objArr[0]) != null) {
            long j = this.a;
            if (to6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) to6Var.f(j);
                nv7[] nv7VarArr = this.b;
                if (nv7VarArr[0] != null) {
                    rv7.f(this.c).n(nv7VarArr[0], i3);
                    nv7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
