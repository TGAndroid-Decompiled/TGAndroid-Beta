package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ef2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public ef2(e40 e40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = e40Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef2.run():void");
    }

    public ef2(gf2 gf2Var, TLObject tLObject, long j, boolean z, String str, ud udVar) {
        this.e = gf2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public ef2(l85 l85Var, long j, String str, boolean z, yjf yjfVar) {
        this.e = l85Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = yjfVar;
    }

    public ef2(wi7 wi7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = wi7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public ef2(Context context, String str, long j, boolean z, t11 t11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = t11Var;
    }
}
