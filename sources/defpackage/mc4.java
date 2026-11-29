package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class mc4 implements Runnable {
    public final ad4 a;
    public final kc4[] b;
    public final TLRPC.Document c;
    public final ep5 d;
    public final Object e;
    public final int f;
    public final lc4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public mc4(ad4 ad4Var, kc4[] kc4VarArr, TLRPC.Document document, ep5 ep5Var, Object obj, int i, lc4 lc4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ad4Var;
        this.b = kc4VarArr;
        this.c = document;
        this.d = ep5Var;
        this.e = obj;
        this.f = i;
        this.h = lc4Var;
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
        ep5 ep5Var = this.d;
        String str = null;
        if (document == null && ep5Var != null) {
            tL_fileLocationToBeDeprecated = ep5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && ep5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && ep5Var != null) {
            j = ep5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.Y(document, null, null, tL_fileLocationToBeDeprecated, ep5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
