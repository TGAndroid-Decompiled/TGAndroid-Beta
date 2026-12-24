package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class pdd implements View.OnAttachStateChangeListener {
    public final ns5 a;
    public final TL_wallet.walletTransaction[] b;
    public final odd c;
    public final int d;
    public final dyc e;
    public final oz7[] f;
    public final String[] h;
    public final boolean[] n;

    public pdd(ns5 ns5Var, TL_wallet.walletTransaction[] wallettransactionArr, odd oddVar, int i, dyc dycVar, oz7[] oz7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ns5Var;
        this.b = wallettransactionArr;
        this.c = oddVar;
        this.d = i;
        this.e = dycVar;
        this.f = oz7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        odd oddVar = this.c;
        if (oddVar != null) {
            int i = this.d;
            j38.f(i).b(oddVar, j38.i4);
            j38.f(i).b(oddVar, j38.j4);
        }
        dyc dycVar = this.e;
        if (dycVar != null) {
            this.f[0].m(new d0d(dycVar, this.h, this.n, (byte) 15));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        odd oddVar = this.c;
        if (oddVar != null) {
            int i = this.d;
            j38.f(i).n(oddVar, j38.i4);
            j38.f(i).n(oddVar, j38.j4);
        }
    }
}
