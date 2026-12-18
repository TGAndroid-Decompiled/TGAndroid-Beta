package defpackage;

import android.view.ViewTreeObserver;
public final class j75 extends it9 {
    public final ViewTreeObserver V;
    public final b75 W;

    public j75(long j, String str, long j2, f6c f6cVar, ViewTreeObserver viewTreeObserver, b75 b75Var) {
        super(j, str, j2, f6cVar);
        this.V = viewTreeObserver;
        this.W = b75Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.V.removeOnPreDrawListener(this.W);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.V.addOnPreDrawListener(this.W);
    }
}
