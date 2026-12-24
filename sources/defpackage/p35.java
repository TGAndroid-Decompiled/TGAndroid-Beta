package defpackage;

import android.view.ViewTreeObserver;
public final class p35 extends ho9 {
    public final ViewTreeObserver S;
    public final h35 T;

    public p35(long j, String str, long j2, k0c k0cVar, ViewTreeObserver viewTreeObserver, h35 h35Var) {
        super(j, str, j2, k0cVar);
        this.S = viewTreeObserver;
        this.T = h35Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.S.removeOnPreDrawListener(this.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.S.addOnPreDrawListener(this.T);
    }
}
