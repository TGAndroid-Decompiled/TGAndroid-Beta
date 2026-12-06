package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class e14 extends e2a {
    public int h;
    public boolean n;
    public float r;
    public final f14 s;

    public e14(f14 f14Var, Context context) {
        super(context);
        float f;
        this.s = f14Var;
        boolean z = f14Var.h;
        this.n = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.r = f;
        setSmoothScrollingEnabled(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setNestedScrollingEnabled(true);
        gwb gwbVar = new gwb((byte) 5, context, this);
        this.b = gwbVar;
        gwbVar.setOrientation(0);
        addView(this.b, new FrameLayout.LayoutParams(-2, -1));
        for (int i = 0; i < 8; i++) {
            int i2 = f14.e0[i];
            d14 d14Var = new d14(this, context, f14.f0[i]);
            d14Var.setContentDescription(f14.f(i));
            this.b.addView(d14Var);
        }
    }

    public final void d(MotionEvent motionEvent) {
        if (this.n && !this.d) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        return;
                    }
                } else {
                    this.a = false;
                    return;
                }
            }
            this.a = true;
            if (!this.d) {
                this.e = -1;
            }
            this.s.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.W1(this.r, ul.M(30.0f), ul.M(Math.min(5.7f, this.b.getChildCount()) * 32.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(30.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
