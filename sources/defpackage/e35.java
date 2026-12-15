package defpackage;

import android.view.ViewTreeObserver;
public final class e35 extends hm9 {
    public final ViewTreeObserver R;
    public final w25 S;

    public e35(long j, String str, long j2, yxb yxbVar, ViewTreeObserver viewTreeObserver, w25 w25Var) {
        super(j, str, j2, yxbVar);
        this.R = viewTreeObserver;
        this.S = w25Var;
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
