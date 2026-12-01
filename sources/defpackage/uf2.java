package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uf2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public uf2(s20 s20Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = s20Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.run():void");
    }

    public uf2(dg2 dg2Var, TLObject tLObject, long j, boolean z, String str, jc jcVar) {
        this.e = dg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public uf2(j65 j65Var, long j, String str, boolean z, shc shcVar) {
        this.e = j65Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = shcVar;
    }

    public uf2(vi7 vi7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = vi7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public uf2(Context context, String str, long j, boolean z, x01 x01Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = x01Var;
    }
}
