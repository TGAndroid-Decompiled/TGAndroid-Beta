package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class it0 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public it0(int i, jxb jxbVar, xt0 xt0Var, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, t00 t00Var, e eVar, long j) {
        this.d = i;
        this.b = jxbVar;
        this.e = xt0Var;
        this.f = t0cVar;
        this.h = twoStepVerificationActivity;
        this.n = t00Var;
        this.r = eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it0.run():void");
    }

    public it0(pe peVar, int i, String str, k1c k1cVar, f1c f1cVar, byte[] bArr, byte[] bArr2, long j) {
        this.b = peVar;
        this.d = i;
        this.e = str;
        this.f = k1cVar;
        this.h = f1cVar;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public it0(jxb jxbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, xt0 xt0Var, t00 t00Var, int i) {
        this.e = jxbVar;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = xt0Var;
        this.r = t00Var;
        this.d = i;
    }

    public it0(TLObject tLObject, int i, bf bfVar, Context context, long j, wue wueVar, hv0 hv0Var, p pVar) {
        this.b = tLObject;
        this.d = i;
        this.e = bfVar;
        this.f = context;
        this.c = j;
        this.h = wueVar;
        this.n = hv0Var;
        this.r = pVar;
    }

    public it0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, s8d s8dVar, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = s8dVar;
        this.r = str3;
        this.c = j;
    }
}
