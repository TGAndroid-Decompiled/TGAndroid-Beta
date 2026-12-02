package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public hg2(f30 f30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = f30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.run():void");
    }

    public hg2(qg2 qg2Var, TLObject tLObject, long j, boolean z, String str, rc rcVar) {
        this.e = qg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public hg2(d75 d75Var, long j, String str, boolean z, qic qicVar) {
        this.e = d75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = qicVar;
    }

    public hg2(pj7 pj7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = pj7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public hg2(Context context, String str, long j, boolean z, j11 j11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = j11Var;
    }
}
