package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bi2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public bi2(z30 z30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = z30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi2.run():void");
    }

    public bi2(ki2 ki2Var, TLObject tLObject, long j, boolean z, String str, vc vcVar) {
        this.e = ki2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public bi2(ge5 ge5Var, long j, String str, boolean z, yvc yvcVar) {
        this.e = ge5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = yvcVar;
    }

    public bi2(sr7 sr7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = sr7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public bi2(Context context, String str, long j, boolean z, k21 k21Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = k21Var;
    }
}
