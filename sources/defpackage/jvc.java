package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class jvc implements View.OnAttachStateChangeListener {
    public final cj5 a;
    public final TL_wallet.walletTransaction[] b;
    public final ivc c;
    public final int d;
    public final lhc e;
    public final wo7[] f;
    public final String[] h;
    public final boolean[] n;

    public jvc(cj5 cj5Var, TL_wallet.walletTransaction[] wallettransactionArr, ivc ivcVar, int i, lhc lhcVar, wo7[] wo7VarArr, String[] strArr, boolean[] zArr) {
        this.a = cj5Var;
        this.b = wallettransactionArr;
        this.c = ivcVar;
        this.d = i;
        this.e = lhcVar;
        this.f = wo7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ivc ivcVar = this.c;
        if (ivcVar != null) {
            int i = this.d;
            nr7.f(i).b(ivcVar, nr7.c4);
            nr7.f(i).b(ivcVar, nr7.d4);
        }
        lhc lhcVar = this.e;
        if (lhcVar != null) {
            this.f[0].n(new jyb(lhcVar, this.h, this.n, (byte) 26));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        ivc ivcVar = this.c;
        if (ivcVar != null) {
            int i = this.d;
            nr7.f(i).n(ivcVar, nr7.c4);
            nr7.f(i).n(ivcVar, nr7.d4);
        }
    }
}
