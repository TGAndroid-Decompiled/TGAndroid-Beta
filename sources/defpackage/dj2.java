package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dj2 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public dj2(a50 a50Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = a50Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.run():void");
    }

    public dj2(mj2 mj2Var, TLObject tLObject, long j, boolean z, String str, wd wdVar) {
        this.e = mj2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public dj2(lf5 lf5Var, long j, String str, boolean z, cxc cxcVar) {
        this.e = lf5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = cxcVar;
    }

    public dj2(qs7 qs7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = qs7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public dj2(Context context, String str, long j, boolean z, j31 j31Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = j31Var;
    }
}
