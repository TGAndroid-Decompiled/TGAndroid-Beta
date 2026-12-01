package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class hd4 implements Runnable {
    public final vd4 a;
    public final fd4[] b;
    public final TLRPC.Document c;
    public final jq5 d;
    public final Object e;
    public final int f;
    public final gd4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public hd4(vd4 vd4Var, fd4[] fd4VarArr, TLRPC.Document document, jq5 jq5Var, Object obj, int i, gd4 gd4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = vd4Var;
        this.b = fd4VarArr;
        this.c = document;
        this.d = jq5Var;
        this.e = obj;
        this.f = i;
        this.h = gd4Var;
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
        jq5 jq5Var = this.d;
        String str = null;
        if (document == null && jq5Var != null) {
            tL_fileLocationToBeDeprecated = jq5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && jq5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && jq5Var != null) {
            j = jq5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, jq5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
