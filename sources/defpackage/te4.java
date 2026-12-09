package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class te4 implements Runnable {
    public final hf4 a;
    public final re4[] b;
    public final TLRPC.Document c;
    public final ws5 d;
    public final Object e;
    public final int f;
    public final se4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public te4(hf4 hf4Var, re4[] re4VarArr, TLRPC.Document document, ws5 ws5Var, Object obj, int i, se4 se4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = hf4Var;
        this.b = re4VarArr;
        this.c = document;
        this.d = ws5Var;
        this.e = obj;
        this.f = i;
        this.h = se4Var;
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
        ws5 ws5Var = this.d;
        String str = null;
        if (document == null && ws5Var != null) {
            tL_fileLocationToBeDeprecated = ws5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && ws5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && ws5Var != null) {
            j = ws5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, ws5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
