package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class dyc implements View.OnAttachStateChangeListener {
    public final lk5 a;
    public final TL_wallet.walletTransaction[] b;
    public final cyc c;
    public final int d;
    public final fkc e;
    public final dq7[] f;
    public final String[] h;
    public final boolean[] n;

    public dyc(lk5 lk5Var, TL_wallet.walletTransaction[] wallettransactionArr, cyc cycVar, int i, fkc fkcVar, dq7[] dq7VarArr, String[] strArr, boolean[] zArr) {
        this.a = lk5Var;
        this.b = wallettransactionArr;
        this.c = cycVar;
        this.d = i;
        this.e = fkcVar;
        this.f = dq7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        cyc cycVar = this.c;
        if (cycVar != null) {
            int i = this.d;
            yt7.f(i).b(cycVar, yt7.e4);
            yt7.f(i).b(cycVar, yt7.f4);
        }
        fkc fkcVar = this.e;
        if (fkcVar != null) {
            this.f[0].n(new oyb(fkcVar, this.h, this.n, (byte) 29));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        cyc cycVar = this.c;
        if (cycVar != null) {
            int i = this.d;
            yt7.f(i).n(cycVar, yt7.e4);
            yt7.f(i).n(cycVar, yt7.f4);
        }
    }
}
