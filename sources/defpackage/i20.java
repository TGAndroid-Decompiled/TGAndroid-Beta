package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class i20 extends FrameLayout {
    public final ne0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final s20 e;

    public i20(s20 s20Var, Activity activity) {
        super(activity);
        this.e = s20Var;
        this.a = new ne0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new ne0(activity);
            this.a[i].getImageReceiver().h1 = new vg(this, i, (byte) 1);
            this.a[i].setRoundRadius(gl.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], rxe.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        s20 s20Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                s20Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            s20Var.L0(false, true);
        }
        return true;
    }
}
