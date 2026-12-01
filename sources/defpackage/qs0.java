package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qs0 implements jr7 {
    public final long a;
    public final jr7[] b;
    public final int c;
    public final ns0 d;

    public qs0(long j, jr7[] jr7VarArr, int i, ns0 ns0Var) {
        this.a = j;
        this.b = jr7VarArr;
        this.c = i;
        this.d = ns0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gl6 gl6Var;
        int i3 = nr7.w0;
        if (i == i3 && (gl6Var = (gl6) objArr[0]) != null) {
            long j = this.a;
            if (gl6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) gl6Var.f(j);
                jr7[] jr7VarArr = this.b;
                if (jr7VarArr[0] != null) {
                    nr7.f(this.c).n(jr7VarArr[0], i3);
                    jr7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
