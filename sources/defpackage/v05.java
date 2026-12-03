package defpackage;

import android.view.ViewTreeObserver;
public final class v05 extends xi9 {
    public final ViewTreeObserver d0;
    public final n05 e0;

    public v05(long j, String str, long j2, rtb rtbVar, ViewTreeObserver viewTreeObserver, n05 n05Var) {
        super(j, str, j2, rtbVar);
        this.d0 = viewTreeObserver;
        this.e0 = n05Var;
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
