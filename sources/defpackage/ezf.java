package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class ezf implements View.OnAttachStateChangeListener {
    public final nj5 a;
    public final TL_wallet.walletTransaction[] b;
    public final dzf c;
    public final int d;
    public final rjf e;
    public final ep7[] f;
    public final String[] h;
    public final boolean[] n;

    public ezf(nj5 nj5Var, TL_wallet.walletTransaction[] wallettransactionArr, dzf dzfVar, int i, rjf rjfVar, ep7[] ep7VarArr, String[] strArr, boolean[] zArr) {
        this.a = nj5Var;
        this.b = wallettransactionArr;
        this.c = dzfVar;
        this.d = i;
        this.e = rjfVar;
        this.f = ep7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        dzf dzfVar = this.c;
        if (dzfVar != null) {
            int i = this.d;
            ws7.f(i).b(dzfVar, ws7.i4);
            ws7.f(i).b(dzfVar, ws7.j4);
        }
        rjf rjfVar = this.e;
        if (rjfVar != null) {
            this.f[0].n(new gmf(rjfVar, this.h, this.n, (byte) 14));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        dzf dzfVar = this.c;
        if (dzfVar != null) {
            int i = this.d;
            ws7.f(i).n(dzfVar, ws7.i4);
            ws7.f(i).n(dzfVar, ws7.j4);
        }
    }
}
