package defpackage;

import android.view.ViewTreeObserver;
public final class k45 extends ol9 {
    public final ViewTreeObserver W;
    public final c45 X;

    public k45(long j, String str, long j2, wie wieVar, ViewTreeObserver viewTreeObserver, c45 c45Var) {
        super(j, str, j2, wieVar);
        this.W = viewTreeObserver;
        this.X = c45Var;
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
