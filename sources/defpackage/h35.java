package defpackage;

import android.view.ViewTreeObserver;
public final class h35 extends km9 {
    public final ViewTreeObserver R;
    public final z25 S;

    public h35(long j, String str, long j2, cyb cybVar, ViewTreeObserver viewTreeObserver, z25 z25Var) {
        super(j, str, j2, cybVar);
        this.R = viewTreeObserver;
        this.S = z25Var;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.R.removeOnPreDrawListener(this.S);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.R.addOnPreDrawListener(this.S);
    }
}
