package defpackage;

import android.view.ViewTreeObserver;
public final class s15 extends uh9 {
    public final ViewTreeObserver U;
    public final l15 V;

    public s15(long j, String str, long j2, wue wueVar, ViewTreeObserver viewTreeObserver, l15 l15Var) {
        super(j, str, j2, wueVar);
        this.U = viewTreeObserver;
        this.V = l15Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.U.removeOnPreDrawListener(this.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.U.addOnPreDrawListener(this.V);
    }
}
