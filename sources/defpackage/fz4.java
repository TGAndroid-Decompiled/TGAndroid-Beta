package defpackage;

import android.view.ViewTreeObserver;
public final class fz4 extends eh9 {
    public final ViewTreeObserver d0;
    public final xy4 e0;

    public fz4(long j, String str, long j2, trb trbVar, ViewTreeObserver viewTreeObserver, xy4 xy4Var) {
        super(j, str, j2, trbVar);
        this.d0 = viewTreeObserver;
        this.e0 = xy4Var;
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
