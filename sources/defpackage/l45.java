package defpackage;

import android.view.ViewTreeObserver;
public final class l45 extends hn9 {
    public final ViewTreeObserver U;
    public final d45 V;

    public l45(long j, String str, long j2, ule uleVar, ViewTreeObserver viewTreeObserver, d45 d45Var) {
        super(j, str, j2, uleVar);
        this.U = viewTreeObserver;
        this.V = d45Var;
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
