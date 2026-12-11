package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class oyc implements View.OnAttachStateChangeListener {
    public final ol5 a;
    public final TL_wallet.walletTransaction[] b;
    public final myc c;
    public final int d;
    public final qkc e;
    public final yq7[] f;
    public final String[] h;
    public final boolean[] n;

    public oyc(ol5 ol5Var, TL_wallet.walletTransaction[] wallettransactionArr, myc mycVar, int i, qkc qkcVar, yq7[] yq7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ol5Var;
        this.b = wallettransactionArr;
        this.c = mycVar;
        this.d = i;
        this.e = qkcVar;
        this.f = yq7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        myc mycVar = this.c;
        if (mycVar != null) {
            int i = this.d;
            ru7.f(i).b(mycVar, ru7.e4);
            ru7.f(i).b(mycVar, ru7.f4);
        }
        qkc qkcVar = this.e;
        if (qkcVar != null) {
            this.f[0].n(new nyc(qkcVar, this.h, this.n, (byte) 0));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        myc mycVar = this.c;
        if (mycVar != null) {
            int i = this.d;
            ru7.f(i).n(mycVar, ru7.e4);
            ru7.f(i).n(mycVar, ru7.f4);
        }
    }
}
