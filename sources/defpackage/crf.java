package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class crf implements View.OnAttachStateChangeListener {
    public final rm5 a;
    public final TL_wallet.walletTransaction[] b;
    public final brf c;
    public final int d;
    public final nbf e;
    public final kt7[] f;
    public final String[] h;
    public final boolean[] n;

    public crf(rm5 rm5Var, TL_wallet.walletTransaction[] wallettransactionArr, brf brfVar, int i, nbf nbfVar, kt7[] kt7VarArr, String[] strArr, boolean[] zArr) {
        this.a = rm5Var;
        this.b = wallettransactionArr;
        this.c = brfVar;
        this.d = i;
        this.e = nbfVar;
        this.f = kt7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        brf brfVar = this.c;
        if (brfVar != null) {
            int i = this.d;
            ex7.f(i).b(brfVar, ex7.i4);
            ex7.f(i).b(brfVar, ex7.j4);
        }
        nbf nbfVar = this.e;
        if (nbfVar != null) {
            this.f[0].m(new def(nbfVar, this.h, this.n, (byte) 14));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        brf brfVar = this.c;
        if (brfVar != null) {
            int i = this.d;
            ex7.f(i).n(brfVar, ex7.i4);
            ex7.f(i).n(brfVar, ex7.j4);
        }
    }
}
