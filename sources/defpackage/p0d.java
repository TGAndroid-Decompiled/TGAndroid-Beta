package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class p0d implements View.OnAttachStateChangeListener {
    public final lm5 a;
    public final TL_wallet.walletTransaction[] b;
    public final o0d c;
    public final int d;
    public final qmc e;
    public final xr7[] f;
    public final String[] h;
    public final boolean[] n;

    public p0d(lm5 lm5Var, TL_wallet.walletTransaction[] wallettransactionArr, o0d o0dVar, int i, qmc qmcVar, xr7[] xr7VarArr, String[] strArr, boolean[] zArr) {
        this.a = lm5Var;
        this.b = wallettransactionArr;
        this.c = o0dVar;
        this.d = i;
        this.e = qmcVar;
        this.f = xr7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        o0d o0dVar = this.c;
        if (o0dVar != null) {
            int i = this.d;
            rv7.f(i).b(o0dVar, rv7.e4);
            rv7.f(i).b(o0dVar, rv7.f4);
        }
        qmc qmcVar = this.e;
        if (qmcVar != null) {
            this.f[0].n(new b0d(qmcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        o0d o0dVar = this.c;
        if (o0dVar != null) {
            int i = this.d;
            rv7.f(i).n(o0dVar, rv7.e4);
            rv7.f(i).n(o0dVar, rv7.f4);
        }
    }
}
