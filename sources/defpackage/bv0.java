package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bv0 implements f38 {
    public final long a;
    public final f38[] b;
    public final int c;
    public final yu0 d;

    public bv0(long j, f38[] f38VarArr, int i, yu0 yu0Var) {
        this.a = j;
        this.b = f38VarArr;
        this.c = i;
        this.d = yu0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mv6 mv6Var;
        int i3 = j38.y0;
        if (i == i3 && (mv6Var = (mv6) objArr[0]) != null) {
            long j = this.a;
            if (mv6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) mv6Var.f(j);
                f38[] f38VarArr = this.b;
                if (f38VarArr[0] != null) {
                    j38.f(this.c).n(f38VarArr[0], i3);
                    f38VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
