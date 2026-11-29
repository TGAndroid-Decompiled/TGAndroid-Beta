package defpackage;

import android.view.ViewTreeObserver;
public final class gz4 extends hg9 {
    public final ViewTreeObserver d0;
    public final yy4 e0;

    public gz4(long j, String str, long j2, wqb wqbVar, ViewTreeObserver viewTreeObserver, yy4 yy4Var) {
        super(j, str, j2, wqbVar);
        this.d0 = viewTreeObserver;
        this.e0 = yy4Var;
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
