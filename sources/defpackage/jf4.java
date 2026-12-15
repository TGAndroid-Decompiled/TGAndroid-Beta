package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class jf4 implements Runnable {
    public final xf4 a;
    public final hf4[] b;
    public final TLRPC.Document c;
    public final tt5 d;
    public final Object e;
    public final int f;
    public final if4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public jf4(xf4 xf4Var, hf4[] hf4VarArr, TLRPC.Document document, tt5 tt5Var, Object obj, int i, if4 if4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = xf4Var;
        this.b = hf4VarArr;
        this.c = document;
        this.d = tt5Var;
        this.e = obj;
        this.f = i;
        this.h = if4Var;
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
        tt5 tt5Var = this.d;
        String str = null;
        if (document == null && tt5Var != null) {
            tL_fileLocationToBeDeprecated = tt5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && tt5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && tt5Var != null) {
            j = tt5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, tt5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
