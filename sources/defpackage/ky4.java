package defpackage;

import android.view.ViewTreeObserver;
public final class ky4 extends xf9 {
    public final ViewTreeObserver d0;
    public final cy4 e0;

    public ky4(long j, String str, long j2, kqb kqbVar, ViewTreeObserver viewTreeObserver, cy4 cy4Var) {
        super(j, str, j2, kqbVar);
        this.d0 = viewTreeObserver;
        this.e0 = cy4Var;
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
