package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class g0d implements View.OnAttachStateChangeListener {
    public final jm5 a;
    public final TL_wallet.walletTransaction[] b;
    public final f0d c;
    public final int d;
    public final jmc e;
    public final ur7[] f;
    public final String[] h;
    public final boolean[] n;

    public g0d(jm5 jm5Var, TL_wallet.walletTransaction[] wallettransactionArr, f0d f0dVar, int i, jmc jmcVar, ur7[] ur7VarArr, String[] strArr, boolean[] zArr) {
        this.a = jm5Var;
        this.b = wallettransactionArr;
        this.c = f0dVar;
        this.d = i;
        this.e = jmcVar;
        this.f = ur7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        f0d f0dVar = this.c;
        if (f0dVar != null) {
            int i = this.d;
            ov7.f(i).b(f0dVar, ov7.e4);
            ov7.f(i).b(f0dVar, ov7.f4);
        }
        jmc jmcVar = this.e;
        if (jmcVar != null) {
            this.f[0].n(new szc(jmcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        f0d f0dVar = this.c;
        if (f0dVar != null) {
            int i = this.d;
            ov7.f(i).n(f0dVar, ov7.e4);
            ov7.f(i).n(f0dVar, ov7.f4);
        }
    }
}
