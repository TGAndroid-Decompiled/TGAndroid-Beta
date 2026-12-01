package defpackage;

import android.view.ViewTreeObserver;
public final class b05 extends fi9 {
    public final ViewTreeObserver d0;
    public final tz4 e0;

    public b05(long j, String str, long j2, vsb vsbVar, ViewTreeObserver viewTreeObserver, tz4 tz4Var) {
        super(j, str, j2, vsbVar);
        this.d0 = viewTreeObserver;
        this.e0 = tz4Var;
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
