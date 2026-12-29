package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jm7 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Cloneable h;
    public final Object n;
    public final Object r;
    public final Object s;

    public jm7(cn7 cn7Var, int i, ArrayList arrayList, int i2, sp6 sp6Var, sp6 sp6Var2, ArrayList arrayList2, ArrayList arrayList3, CountDownLatch countDownLatch) {
        this.d = cn7Var;
        this.c = i;
        this.e = arrayList;
        this.b = i2;
        this.n = sp6Var;
        this.r = sp6Var2;
        this.f = arrayList2;
        this.h = arrayList3;
        this.s = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm7.run():void");
    }

    public jm7(Runnable runnable, TLObject tLObject, k2d k2dVar, Bundle bundle, e eVar, boolean z, TLRPC.TL_error tL_error, int i, nod nodVar) {
        this.d = runnable;
        this.e = tLObject;
        this.f = k2dVar;
        this.h = bundle;
        this.n = eVar;
        this.b = z;
        this.r = tL_error;
        this.c = i;
        this.s = nodVar;
    }
}
