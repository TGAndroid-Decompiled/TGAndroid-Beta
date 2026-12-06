package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public mg2(l30 l30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = l30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg2.run():void");
    }

    public mg2(vg2 vg2Var, TLObject tLObject, long j, boolean z, String str, uc ucVar) {
        this.e = vg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public mg2(s75 s75Var, long j, String str, boolean z, mkc mkcVar) {
        this.e = s75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = mkcVar;
    }

    public mg2(gk7 gk7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = gk7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public mg2(Context context, String str, long j, boolean z, p11 p11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = p11Var;
    }
}
