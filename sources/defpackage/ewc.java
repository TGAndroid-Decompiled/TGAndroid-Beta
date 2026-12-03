package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class ewc implements View.OnAttachStateChangeListener {
    public final vj5 a;
    public final TL_wallet.walletTransaction[] b;
    public final dwc c;
    public final int d;
    public final iic e;
    public final lp7[] f;
    public final String[] h;
    public final boolean[] n;

    public ewc(vj5 vj5Var, TL_wallet.walletTransaction[] wallettransactionArr, dwc dwcVar, int i, iic iicVar, lp7[] lp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = vj5Var;
        this.b = wallettransactionArr;
        this.c = dwcVar;
        this.d = i;
        this.e = iicVar;
        this.f = lp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        dwc dwcVar = this.c;
        if (dwcVar != null) {
            int i = this.d;
            ds7.f(i).b(dwcVar, ds7.c4);
            ds7.f(i).b(dwcVar, ds7.d4);
        }
        iic iicVar = this.e;
        if (iicVar != null) {
            this.f[0].n(new tyb(iicVar, this.h, this.n, (byte) 27));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        dwc dwcVar = this.c;
        if (dwcVar != null) {
            int i = this.d;
            ds7.f(i).n(dwcVar, ds7.c4);
            ds7.f(i).n(dwcVar, ds7.d4);
        }
    }
}
