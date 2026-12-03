package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ct0 implements zr7 {
    public final long a;
    public final zr7[] b;
    public final int c;
    public final zs0 d;

    public ct0(long j, zr7[] zr7VarArr, int i, zs0 zs0Var) {
        this.a = j;
        this.b = zr7VarArr;
        this.c = i;
        this.d = zs0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zl6 zl6Var;
        int i3 = ds7.w0;
        if (i == i3 && (zl6Var = (zl6) objArr[0]) != null) {
            long j = this.a;
            if (zl6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) zl6Var.f(j);
                zr7[] zr7VarArr = this.b;
                if (zr7VarArr[0] != null) {
                    ds7.f(this.c).n(zr7VarArr[0], i3);
                    zr7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
