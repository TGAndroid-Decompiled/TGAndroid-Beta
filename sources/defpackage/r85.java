package defpackage;

import android.view.ViewTreeObserver;
public final class r85 extends zu9 {
    public final ViewTreeObserver V;
    public final j85 W;

    public r85(long j, String str, long j2, h8c h8cVar, ViewTreeObserver viewTreeObserver, j85 j85Var) {
        super(j, str, j2, h8cVar);
        this.V = viewTreeObserver;
        this.W = j85Var;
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
