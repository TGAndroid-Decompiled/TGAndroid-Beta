package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ct0 implements as7 {
    public final long a;
    public final as7[] b;
    public final int c;
    public final zs0 d;

    public ct0(long j, as7[] as7VarArr, int i, zs0 zs0Var) {
        this.a = j;
        this.b = as7VarArr;
        this.c = i;
        this.d = zs0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        am6 am6Var;
        int i3 = es7.w0;
        if (i == i3 && (am6Var = (am6) objArr[0]) != null) {
            long j = this.a;
            if (am6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) am6Var.f(j);
                as7[] as7VarArr = this.b;
                if (as7VarArr[0] != null) {
                    es7.f(this.c).n(as7VarArr[0], i3);
                    as7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
