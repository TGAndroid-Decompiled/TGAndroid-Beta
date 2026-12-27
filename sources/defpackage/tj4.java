package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class tj4 implements Runnable {
    public final hk4 a;
    public final rj4[] b;
    public final TLRPC.Document c;
    public final oz5 d;
    public final Object e;
    public final int f;
    public final sj4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public tj4(hk4 hk4Var, rj4[] rj4VarArr, TLRPC.Document document, oz5 oz5Var, Object obj, int i, sj4 sj4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = hk4Var;
        this.b = rj4VarArr;
        this.c = document;
        this.d = oz5Var;
        this.e = obj;
        this.f = i;
        this.h = sj4Var;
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
        oz5 oz5Var = this.d;
        String str = null;
        if (document == null && oz5Var != null) {
            tL_fileLocationToBeDeprecated = oz5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && oz5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && oz5Var != null) {
            j = oz5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, oz5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
