package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public pg2(p30 p30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = p30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg2.run():void");
    }

    public pg2(yg2 yg2Var, TLObject tLObject, long j, boolean z, String str, uc ucVar) {
        this.e = yg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public pg2(w85 w85Var, long j, String str, boolean z, xkc xkcVar) {
        this.e = w85Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = xkcVar;
    }

    public pg2(zk7 zk7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = zk7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public pg2(Context context, String str, long j, boolean z, u11 u11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = u11Var;
    }
}
