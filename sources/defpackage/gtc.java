package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class gtc implements View.OnAttachStateChangeListener {
    public final vh5 a;
    public final TL_wallet.walletTransaction[] b;
    public final ftc c;
    public final int d;
    public final kfc e;
    public final pn7[] f;
    public final String[] h;
    public final boolean[] n;

    public gtc(vh5 vh5Var, TL_wallet.walletTransaction[] wallettransactionArr, ftc ftcVar, int i, kfc kfcVar, pn7[] pn7VarArr, String[] strArr, boolean[] zArr) {
        this.a = vh5Var;
        this.b = wallettransactionArr;
        this.c = ftcVar;
        this.d = i;
        this.e = kfcVar;
        this.f = pn7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ftc ftcVar = this.c;
        if (ftcVar != null) {
            int i = this.d;
            op7.f(i).b(ftcVar, op7.d4);
            op7.f(i).b(ftcVar, op7.e4);
        }
        kfc kfcVar = this.e;
        if (kfcVar != null) {
            this.f[0].n(new c9c(kfcVar, this.h, this.n, (byte) 21));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        ftc ftcVar = this.c;
        if (ftcVar != null) {
            int i = this.d;
            op7.f(i).n(ftcVar, op7.d4);
            op7.f(i).n(ftcVar, op7.e4);
        }
    }
}
