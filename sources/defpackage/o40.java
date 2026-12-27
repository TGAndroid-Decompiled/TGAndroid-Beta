package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class o40 extends FrameLayout {
    public final vg0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final y40 e;

    public o40(y40 y40Var, Activity activity) {
        super(activity);
        this.e = y40Var;
        this.a = new vg0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new vg0(activity);
            this.a[i].getImageReceiver().k1 = new qi(this, i, (byte) 1);
            this.a[i].setRoundRadius(an.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], tzg.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        y40 y40Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                y40Var.M0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            y40Var.M0(false, true);
        }
        return true;
    }
}
