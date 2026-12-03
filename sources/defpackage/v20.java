package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class v20 extends FrameLayout {
    public final af0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final f30 e;

    public v20(f30 f30Var, Activity activity) {
        super(activity);
        this.e = f30Var;
        this.a = new af0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new af0(activity);
            this.a[i].getImageReceiver().h1 = new dh(this, i, (byte) 1);
            this.a[i].setRoundRadius(ol.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], sye.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        f30 f30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                f30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            f30Var.L0(false, true);
        }
        return true;
    }
}
