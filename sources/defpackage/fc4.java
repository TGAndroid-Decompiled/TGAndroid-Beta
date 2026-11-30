package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class fc4 implements Runnable {
    public final tc4 a;
    public final dc4[] b;
    public final TLRPC.Document c;
    public final io5 d;
    public final Object e;
    public final int f;
    public final ec4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public fc4(tc4 tc4Var, dc4[] dc4VarArr, TLRPC.Document document, io5 io5Var, Object obj, int i, ec4 ec4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = tc4Var;
        this.b = dc4VarArr;
        this.c = document;
        this.d = io5Var;
        this.e = obj;
        this.f = i;
        this.h = ec4Var;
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
        io5 io5Var = this.d;
        String str = null;
        if (document == null && io5Var != null) {
            tL_fileLocationToBeDeprecated = io5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && io5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && io5Var != null) {
            j = io5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.Z(document, null, null, tL_fileLocationToBeDeprecated, io5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
