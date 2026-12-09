package defpackage;

import android.view.ViewTreeObserver;
public final class p25 extends jl9 {
    public final ViewTreeObserver S;
    public final h25 T;

    public p25(long j, String str, long j2, iwb iwbVar, ViewTreeObserver viewTreeObserver, h25 h25Var) {
        super(j, str, j2, iwbVar);
        this.S = viewTreeObserver;
        this.T = h25Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.S.removeOnPreDrawListener(this.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.S.addOnPreDrawListener(this.T);
    }
}
