package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class b30 extends FrameLayout {
    public final gf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final l30 e;

    public b30(l30 l30Var, Activity activity) {
        super(activity);
        this.e = l30Var;
        this.a = new gf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new gf0(activity);
            this.a[i].getImageReceiver().h1 = new kh(this, i, (byte) 1);
            this.a[i].setRoundRadius(ul.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], n0f.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        l30 l30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                l30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            l30Var.L0(false, true);
        }
        return true;
    }
}
