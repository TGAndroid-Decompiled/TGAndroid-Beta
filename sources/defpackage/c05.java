package defpackage;

import android.view.ViewTreeObserver;
public final class c05 extends ii9 {
    public final ViewTreeObserver d0;
    public final uz4 e0;

    public c05(long j, String str, long j2, ysb ysbVar, ViewTreeObserver viewTreeObserver, uz4 uz4Var) {
        super(j, str, j2, ysbVar);
        this.d0 = viewTreeObserver;
        this.e0 = uz4Var;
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
