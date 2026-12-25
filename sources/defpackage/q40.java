package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class q40 extends FrameLayout {
    public final yg0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final a50 e;

    public q40(a50 a50Var, Activity activity) {
        super(activity);
        this.e = a50Var;
        this.a = new yg0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new yg0(activity);
            this.a[i].getImageReceiver().k1 = new ri(this, i, (byte) 1);
            this.a[i].setRoundRadius(cn.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], eff.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        a50 a50Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                a50Var.M0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            a50Var.M0(false, true);
        }
        return true;
    }
}
