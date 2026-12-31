package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ei7 implements Runnable {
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

    public ei7(wi7 wi7Var, int i, ArrayList arrayList, int i2, bm6 bm6Var, bm6 bm6Var2, ArrayList arrayList2, ArrayList arrayList3, CountDownLatch countDownLatch) {
        this.d = wi7Var;
        this.c = i;
        this.e = arrayList;
        this.b = i2;
        this.n = bm6Var;
        this.r = bm6Var2;
        this.f = arrayList2;
        this.h = arrayList3;
        this.s = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei7.run():void");
    }

    public ei7(Runnable runnable, TLObject tLObject, s8d s8dVar, Bundle bundle, e eVar, boolean z, jxb jxbVar, int i, pxd pxdVar) {
        this.d = runnable;
        this.e = tLObject;
        this.f = s8dVar;
        this.h = bundle;
        this.n = eVar;
        this.b = z;
        this.r = jxbVar;
        this.c = i;
        this.s = pxdVar;
    }
}
