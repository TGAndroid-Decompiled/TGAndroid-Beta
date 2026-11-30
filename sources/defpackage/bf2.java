package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bf2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public bf2(i20 i20Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = i20Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.run():void");
    }

    public bf2(kf2 kf2Var, TLObject tLObject, long j, boolean z, String str, kc kcVar) {
        this.e = kf2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public bf2(l55 l55Var, long j, String str, boolean z, ngc ngcVar) {
        this.e = l55Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = ngcVar;
    }

    public bf2(uh7 uh7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = uh7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public bf2(Context context, String str, long j, boolean z, m01 m01Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = m01Var;
    }
}
