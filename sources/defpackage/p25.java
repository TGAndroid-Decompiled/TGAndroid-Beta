package defpackage;

import android.view.ViewTreeObserver;
public final class p25 extends bl9 {
    public final ViewTreeObserver P;
    public final h25 Q;

    public p25(long j, String str, long j2, ewb ewbVar, ViewTreeObserver viewTreeObserver, h25 h25Var) {
        super(j, str, j2, ewbVar);
        this.P = viewTreeObserver;
        this.Q = h25Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.P.removeOnPreDrawListener(this.Q);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.P.addOnPreDrawListener(this.Q);
    }
}
