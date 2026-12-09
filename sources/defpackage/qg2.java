package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public qg2(q30 q30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = q30Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg2.run():void");
    }

    public qg2(zg2 zg2Var, TLObject tLObject, long j, boolean z, String str, vc vcVar) {
        this.e = zg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public qg2(x85 x85Var, long j, String str, boolean z, glc glcVar) {
        this.e = x85Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = glcVar;
    }

    public qg2(ml7 ml7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = ml7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public qg2(Context context, String str, long j, boolean z, u11 u11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = u11Var;
    }
}
