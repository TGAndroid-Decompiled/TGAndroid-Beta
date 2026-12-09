package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class g30 extends FrameLayout {
    public final lf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final q30 e;

    public g30(q30 q30Var, Activity activity) {
        super(activity);
        this.e = q30Var;
        this.a = new lf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new lf0(activity);
            this.a[i].getImageReceiver().h1 = new qh(this, i, (byte) 1);
            this.a[i].setRoundRadius(bm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], k1f.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        q30 q30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                q30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            q30Var.L0(false, true);
        }
        return true;
    }
}
