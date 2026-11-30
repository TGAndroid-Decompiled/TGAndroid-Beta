package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class af2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public af2(i20 i20Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = i20Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af2.run():void");
    }

    public af2(jf2 jf2Var, TLObject tLObject, long j, boolean z, String str, jc jcVar) {
        this.e = jf2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public af2(h45 h45Var, long j, String str, boolean z, gfc gfcVar) {
        this.e = h45Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = gfcVar;
    }

    public af2(rg7 rg7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = rg7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public af2(Context context, String str, long j, boolean z, m01 m01Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = m01Var;
    }
}
