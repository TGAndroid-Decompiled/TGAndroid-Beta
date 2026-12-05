package defpackage;

import android.view.ViewTreeObserver;
public final class f15 extends ek9 {
    public final ViewTreeObserver d0;
    public final x05 e0;

    public f15(long j, String str, long j2, hvb hvbVar, ViewTreeObserver viewTreeObserver, x05 x05Var) {
        super(j, str, j2, hvbVar);
        this.d0 = viewTreeObserver;
        this.e0 = x05Var;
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
