package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hg2 implements Runnable {
    public final byte a = 4;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public hg2(g30 g30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = g30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.run():void");
    }

    public hg2(qg2 qg2Var, TLObject tLObject, long j, boolean z, String str, sc scVar) {
        this.e = qg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public hg2(m75 m75Var, long j, String str, boolean z, fkc fkcVar) {
        this.e = m75Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = fkcVar;
    }

    public hg2(ak7 ak7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = ak7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public hg2(Context context, String str, long j, boolean z, k11 k11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = k11Var;
    }
}
