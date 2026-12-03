package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class ce4 implements Runnable {
    public final qe4 a;
    public final ae4[] b;
    public final TLRPC.Document c;
    public final er5 d;
    public final Object e;
    public final int f;
    public final be4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public ce4(qe4 qe4Var, ae4[] ae4VarArr, TLRPC.Document document, er5 er5Var, Object obj, int i, be4 be4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = qe4Var;
        this.b = ae4VarArr;
        this.c = document;
        this.d = er5Var;
        this.e = obj;
        this.f = i;
        this.h = be4Var;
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
        er5 er5Var = this.d;
        String str = null;
        if (document == null && er5Var != null) {
            tL_fileLocationToBeDeprecated = er5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && er5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && er5Var != null) {
            j = er5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, er5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
