package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class fwc implements View.OnAttachStateChangeListener {
    public final xj5 a;
    public final TL_wallet.walletTransaction[] b;
    public final ewc c;
    public final int d;
    public final jic e;
    public final mp7[] f;
    public final String[] h;
    public final boolean[] n;

    public fwc(xj5 xj5Var, TL_wallet.walletTransaction[] wallettransactionArr, ewc ewcVar, int i, jic jicVar, mp7[] mp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = xj5Var;
        this.b = wallettransactionArr;
        this.c = ewcVar;
        this.d = i;
        this.e = jicVar;
        this.f = mp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ewc ewcVar = this.c;
        if (ewcVar != null) {
            int i = this.d;
            es7.f(i).b(ewcVar, es7.c4);
            es7.f(i).b(ewcVar, es7.d4);
        }
        jic jicVar = this.e;
        if (jicVar != null) {
            this.f[0].n(new tyb(jicVar, this.h, this.n, (byte) 27));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        ewc ewcVar = this.c;
        if (ewcVar != null) {
            int i = this.d;
            es7.f(i).n(ewcVar, es7.c4);
            es7.f(i).n(ewcVar, es7.d4);
        }
    }
}
