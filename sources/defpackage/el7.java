package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class el7 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Cloneable h;
    public final Object n;
    public final Object r;
    public final Object s;

    public el7(xl7 xl7Var, int i, ArrayList arrayList, int i2, xo6 xo6Var, xo6 xo6Var2, ArrayList arrayList2, ArrayList arrayList3, CountDownLatch countDownLatch) {
        this.d = xl7Var;
        this.c = i;
        this.e = arrayList;
        this.b = i2;
        this.n = xo6Var;
        this.r = xo6Var2;
        this.f = arrayList2;
        this.h = arrayList3;
        this.s = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el7.run():void");
    }

    public el7(Runnable runnable, TLObject tLObject, qzc qzcVar, Bundle bundle, e eVar, boolean z, TLRPC.TL_error tL_error, int i, sld sldVar) {
        this.d = runnable;
        this.e = tLObject;
        this.f = qzcVar;
        this.h = bundle;
        this.n = eVar;
        this.b = z;
        this.r = tL_error;
        this.c = i;
        this.s = sldVar;
    }
}
