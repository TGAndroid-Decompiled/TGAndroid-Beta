package defpackage;

import org.telegram.tgnet.TLRPC;
public final class av0 implements r28 {
    public final long a;
    public final r28[] b;
    public final int c;
    public final xu0 d;

    public av0(long j, r28[] r28VarArr, int i, xu0 xu0Var) {
        this.a = j;
        this.b = r28VarArr;
        this.c = i;
        this.d = xu0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jv6 jv6Var;
        int i3 = v28.y0;
        if (i == i3 && (jv6Var = (jv6) objArr[0]) != null) {
            long j = this.a;
            if (jv6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) jv6Var.f(j);
                r28[] r28VarArr = this.b;
                if (r28VarArr[0] != null) {
                    v28.f(this.c).n(r28VarArr[0], i3);
                    r28VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
