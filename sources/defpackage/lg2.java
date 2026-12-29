package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public lg2(j40 j40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = j40Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg2.run():void");
    }

    public lg2(tg2 tg2Var, TLObject tLObject, long j, boolean z, String str, sd sdVar) {
        this.e = tg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public lg2(fb5 fb5Var, long j, String str, boolean z, ubf ubfVar) {
        this.e = fb5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = ubfVar;
    }

    public lg2(cn7 cn7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = cn7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public lg2(Context context, String str, long j, boolean z, e21 e21Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = e21Var;
    }
}
