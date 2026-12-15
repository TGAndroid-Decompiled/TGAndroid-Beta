package defpackage;

import android.view.ViewTreeObserver;
public final class f35 extends im9 {
    public final ViewTreeObserver R;
    public final x25 S;

    public f35(long j, String str, long j2, ayb aybVar, ViewTreeObserver viewTreeObserver, x25 x25Var) {
        super(j, str, j2, aybVar);
        this.R = viewTreeObserver;
        this.S = x25Var;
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
