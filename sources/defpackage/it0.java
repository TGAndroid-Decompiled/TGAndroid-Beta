package defpackage;

import org.telegram.tgnet.TLRPC;
public final class it0 implements ut7 {
    public final long a;
    public final ut7[] b;
    public final int c;
    public final ft0 d;

    public it0(long j, ut7[] ut7VarArr, int i, ft0 ft0Var) {
        this.a = j;
        this.b = ut7VarArr;
        this.c = i;
        this.d = ft0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qm6 qm6Var;
        int i3 = yt7.y0;
        if (i == i3 && (qm6Var = (qm6) objArr[0]) != null) {
            long j = this.a;
            if (qm6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) qm6Var.f(j);
                ut7[] ut7VarArr = this.b;
                if (ut7VarArr[0] != null) {
                    yt7.f(this.c).n(ut7VarArr[0], i3);
                    ut7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
