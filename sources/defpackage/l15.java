package defpackage;

import android.view.ViewTreeObserver;
public final class l15 extends pk9 {
    public final ViewTreeObserver d0;
    public final d15 e0;

    public l15(long j, String str, long j2, nvb nvbVar, ViewTreeObserver viewTreeObserver, d15 d15Var) {
        super(j, str, j2, nvbVar);
        this.d0 = viewTreeObserver;
        this.e0 = d15Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.d0.removeOnPreDrawListener(this.e0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.d0.addOnPreDrawListener(this.e0);
    }
}
