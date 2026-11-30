package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class guc implements View.OnAttachStateChangeListener {
    public final ei5 a;
    public final TL_wallet.walletTransaction[] b;
    public final fuc c;
    public final int d;
    public final ggc e;
    public final wn7[] f;
    public final String[] h;
    public final boolean[] n;

    public guc(ei5 ei5Var, TL_wallet.walletTransaction[] wallettransactionArr, fuc fucVar, int i, ggc ggcVar, wn7[] wn7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ei5Var;
        this.b = wallettransactionArr;
        this.c = fucVar;
        this.d = i;
        this.e = ggcVar;
        this.f = wn7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        fuc fucVar = this.c;
        if (fucVar != null) {
            int i = this.d;
            lq7.f(i).b(fucVar, lq7.c4);
            lq7.f(i).b(fucVar, lq7.d4);
        }
        ggc ggcVar = this.e;
        if (ggcVar != null) {
            this.f[0].n(new twb(ggcVar, this.h, this.n, (byte) 27));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        fuc fucVar = this.c;
        if (fucVar != null) {
            int i = this.d;
            lq7.f(i).n(fucVar, lq7.c4);
            lq7.f(i).n(fucVar, lq7.d4);
        }
    }
}
