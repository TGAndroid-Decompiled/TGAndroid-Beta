package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_requestSimBind;
import org.telegram.ui.ActionBar.e;
public final class as7 implements Runnable {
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

    public as7(qs7 qs7Var, int i, ArrayList arrayList, int i2, jv6 jv6Var, jv6 jv6Var2, ArrayList arrayList2, ArrayList arrayList3, CountDownLatch countDownLatch) {
        this.d = qs7Var;
        this.c = i;
        this.e = arrayList;
        this.b = i2;
        this.n = jv6Var;
        this.r = jv6Var2;
        this.f = arrayList2;
        this.h = arrayList3;
        this.s = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as7.run():void");
    }

    public as7(Runnable runnable, TLObject tLObject, TLRPC.User user, Bundle bundle, e eVar, boolean z, TLRPC.TL_error tL_error, int i, TLMethod_account_requestSimBind tLMethod_account_requestSimBind) {
        this.d = runnable;
        this.e = tLObject;
        this.f = user;
        this.h = bundle;
        this.n = eVar;
        this.b = z;
        this.r = tL_error;
        this.c = i;
        this.s = tLMethod_account_requestSimBind;
    }
}
