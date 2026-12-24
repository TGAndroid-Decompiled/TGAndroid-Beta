package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fj2 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public fj2(a50 a50Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = a50Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj2.run():void");
    }

    public fj2(oj2 oj2Var, TLObject tLObject, long j, boolean z, String str, wd wdVar) {
        this.e = oj2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public fj2(pf5 pf5Var, long j, String str, boolean z, kyc kycVar) {
        this.e = pf5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = kycVar;
    }

    public fj2(et7 et7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = et7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public fj2(Context context, String str, long j, boolean z, l31 l31Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = l31Var;
    }
}
