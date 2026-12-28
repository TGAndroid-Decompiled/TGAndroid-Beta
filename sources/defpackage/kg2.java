package defpackage;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kg2 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public kg2(j40 j40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = j40Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.run():void");
    }

    public kg2(sg2 sg2Var, TLObject tLObject, long j, boolean z, String str, sd sdVar) {
        this.e = sg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public kg2(db5 db5Var, long j, String str, boolean z, d8f d8fVar) {
        this.e = db5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = d8fVar;
    }

    public kg2(xl7 xl7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = xl7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public kg2(Context context, String str, long j, boolean z, d21 d21Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = d21Var;
    }
}
