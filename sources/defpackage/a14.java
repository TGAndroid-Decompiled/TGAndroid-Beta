package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class a14 extends m0a {
    public int h;
    public boolean n;
    public float r;
    public final b14 s;

    public a14(b14 b14Var, Context context) {
        super(context);
        float f;
        this.s = b14Var;
        boolean z = b14Var.h;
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
        kub kubVar = new kub((byte) 5, context, this);
        this.b = kubVar;
        kubVar.setOrientation(0);
        addView(this.b, new FrameLayout.LayoutParams(-2, -1));
        for (int i = 0; i < 8; i++) {
            int i2 = b14.e0[i];
            z04 z04Var = new z04(this, context, b14.f0[i]);
            z04Var.setContentDescription(b14.f(i));
            this.b.addView(z04Var);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.W1(this.r, pl.M(30.0f), pl.M(Math.min(5.7f, this.b.getChildCount()) * 32.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
