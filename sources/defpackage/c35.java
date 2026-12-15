package defpackage;

import android.view.ViewTreeObserver;
public final class c35 extends em9 {
    public final ViewTreeObserver R;
    public final u25 S;

    public c35(long j, String str, long j2, rxb rxbVar, ViewTreeObserver viewTreeObserver, u25 u25Var) {
        super(j, str, j2, rxbVar);
        this.R = viewTreeObserver;
        this.S = u25Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.R.removeOnPreDrawListener(this.S);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.R.addOnPreDrawListener(this.S);
    }
}
