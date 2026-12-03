package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ig2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public ig2(g30 g30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = g30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig2.run():void");
    }

    public ig2(rg2 rg2Var, TLObject tLObject, long j, boolean z, String str, sc scVar) {
        this.e = rg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public ig2(e75 e75Var, long j, String str, boolean z, qic qicVar) {
        this.e = e75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = qicVar;
    }

    public ig2(pj7 pj7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = pj7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public ig2(Context context, String str, long j, boolean z, k11 k11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = k11Var;
    }
}
