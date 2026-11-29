package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ft0 implements kp7 {
    public final long a;
    public final kp7[] b;
    public final int c;
    public final ct0 d;

    public ft0(long j, kp7[] kp7VarArr, int i, ct0 ct0Var) {
        this.a = j;
        this.b = kp7VarArr;
        this.c = i;
        this.d = ct0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zj6 zj6Var;
        int i3 = op7.w0;
        if (i == i3 && (zj6Var = (zj6) objArr[0]) != null) {
            long j = this.a;
            if (zj6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) zj6Var.f(j);
                kp7[] kp7VarArr = this.b;
                if (kp7VarArr[0] != null) {
                    op7.f(this.c).n(kp7VarArr[0], i3);
                    kp7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
