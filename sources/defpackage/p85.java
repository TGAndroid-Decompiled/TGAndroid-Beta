package defpackage;

import android.view.ViewTreeObserver;
public final class p85 extends zt9 {
    public final ViewTreeObserver W;
    public final h85 X;

    public p85(long j, String str, long j2, z6c z6cVar, ViewTreeObserver viewTreeObserver, h85 h85Var) {
        super(j, str, j2, z6cVar);
        this.W = viewTreeObserver;
        this.X = h85Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.W.removeOnPreDrawListener(this.X);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.W.addOnPreDrawListener(this.X);
    }
}
