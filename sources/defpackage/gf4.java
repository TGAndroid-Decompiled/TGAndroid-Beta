package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class gf4 implements Runnable {
    public final uf4 a;
    public final ef4[] b;
    public final TLRPC.Document c;
    public final gu5 d;
    public final Object e;
    public final int f;
    public final ff4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public gf4(uf4 uf4Var, ef4[] ef4VarArr, TLRPC.Document document, gu5 gu5Var, Object obj, int i, ff4 ff4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = uf4Var;
        this.b = ef4VarArr;
        this.c = document;
        this.d = gu5Var;
        this.e = obj;
        this.f = i;
        this.h = ff4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override
    public final void run() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        long j;
        TLRPC.Document document = this.c;
        gu5 gu5Var = this.d;
        String str = null;
        if (document == null && gu5Var != null) {
            tL_fileLocationToBeDeprecated = gu5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && gu5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && gu5Var != null) {
            j = gu5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, gu5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
