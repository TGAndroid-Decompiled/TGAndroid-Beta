package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class p30 extends FrameLayout {
    public final xf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final z30 e;

    public p30(z30 z30Var, Activity activity) {
        super(activity);
        this.e = z30Var;
        this.a = new xf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new xf0(activity);
            this.a[i].getImageReceiver().k1 = new rh(this, i, (byte) 1);
            this.a[i].setRoundRadius(cm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], zdf.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        z30 z30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                z30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            z30Var.L0(false, true);
        }
        return true;
    }
}
