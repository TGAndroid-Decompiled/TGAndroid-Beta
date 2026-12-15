package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt0 implements kv7 {
    public final long a;
    public final kv7[] b;
    public final int c;
    public final kt0 d;

    public nt0(long j, kv7[] kv7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = kv7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ro6 ro6Var;
        int i3 = ov7.y0;
        if (i == i3 && (ro6Var = (ro6) objArr[0]) != null) {
            long j = this.a;
            if (ro6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ro6Var.f(j);
                kv7[] kv7VarArr = this.b;
                if (kv7VarArr[0] != null) {
                    ov7.f(this.c).n(kv7VarArr[0], i3);
                    kv7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
