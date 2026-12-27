package defpackage;

import android.view.ViewTreeObserver;
public final class m85 extends uu9 {
    public final ViewTreeObserver W;
    public final e85 X;

    public m85(long j, String str, long j2, krd krdVar, ViewTreeObserver viewTreeObserver, e85 e85Var) {
        super(j, str, j2, krdVar);
        this.W = viewTreeObserver;
        this.X = e85Var;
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
