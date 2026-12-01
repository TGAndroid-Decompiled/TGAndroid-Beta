package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class gvc implements View.OnAttachStateChangeListener {
    public final bj5 a;
    public final TL_wallet.walletTransaction[] b;
    public final fvc c;
    public final int d;
    public final ihc e;
    public final vo7[] f;
    public final String[] h;
    public final boolean[] n;

    public gvc(bj5 bj5Var, TL_wallet.walletTransaction[] wallettransactionArr, fvc fvcVar, int i, ihc ihcVar, vo7[] vo7VarArr, String[] strArr, boolean[] zArr) {
        this.a = bj5Var;
        this.b = wallettransactionArr;
        this.c = fvcVar;
        this.d = i;
        this.e = ihcVar;
        this.f = vo7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        fvc fvcVar = this.c;
        if (fvcVar != null) {
            int i = this.d;
            kr7.f(i).b(fvcVar, kr7.c4);
            kr7.f(i).b(fvcVar, kr7.d4);
        }
        ihc ihcVar = this.e;
        if (ihcVar != null) {
            this.f[0].n(new gyb(ihcVar, this.h, this.n, (byte) 26));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        fvc fvcVar = this.c;
        if (fvcVar != null) {
            int i = this.d;
            kr7.f(i).n(fvcVar, kr7.c4);
            kr7.f(i).n(fvcVar, kr7.d4);
        }
    }
}
