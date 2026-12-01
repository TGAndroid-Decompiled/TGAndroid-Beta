package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class kvc implements View.OnAttachStateChangeListener {
    public final bj5 a;
    public final TL_wallet.walletTransaction[] b;
    public final jvc c;
    public final int d;
    public final ohc e;
    public final wo7[] f;
    public final String[] h;
    public final boolean[] n;

    public kvc(bj5 bj5Var, TL_wallet.walletTransaction[] wallettransactionArr, jvc jvcVar, int i, ohc ohcVar, wo7[] wo7VarArr, String[] strArr, boolean[] zArr) {
        this.a = bj5Var;
        this.b = wallettransactionArr;
        this.c = jvcVar;
        this.d = i;
        this.e = ohcVar;
        this.f = wo7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        jvc jvcVar = this.c;
        if (jvcVar != null) {
            int i = this.d;
            or7.f(i).b(jvcVar, or7.c4);
            or7.f(i).b(jvcVar, or7.d4);
        }
        ohc ohcVar = this.e;
        if (ohcVar != null) {
            this.f[0].n(new byb(ohcVar, this.h, this.n, (byte) 27));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        jvc jvcVar = this.c;
        if (jvcVar != null) {
            int i = this.d;
            or7.f(i).n(jvcVar, or7.c4);
            or7.f(i).n(jvcVar, or7.d4);
        }
    }
}
