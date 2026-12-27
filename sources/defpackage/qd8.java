package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class qd8 extends LinearLayout {
    public final TextView a;
    public final pd8 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final sd8 r;

    public qd8(sd8 sd8Var, Context context) {
        super(context);
        this.r = sd8Var;
        setOrientation(0);
        int i = ord.c6;
        ww5 ww5Var = sd8Var.m1;
        setBackground(ord.d0(ord.u0(i, ww5Var), 2, -1));
        pd8 pd8Var = new pd8(this, context);
        this.b = pd8Var;
        addView(pd8Var, tzg.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = ord.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        qsd.s(imageView2, i2, ww5Var, mode);
        pd8Var.addView(this.c, tzg.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        qsd.s(this.d, i2, ww5Var, mode);
        this.d.setVisibility(8);
        pd8Var.addView(this.d, tzg.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, i2, ww5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, tzg.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        qsd.s(imageView4, ord.b7, ww5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, tzg.o(50, -1));
    }

    public final void a(int i, boolean z, boolean z2) {
        if (z2) {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
                a(i, false, false);
                return;
            }
            this.f = z;
            this.d.setImageResource(i);
            this.d.setVisibility(0);
            this.d.setAlpha(1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.h = ofFloat;
            ofFloat.addUpdateListener(new t40((byte) 7, this, z));
            this.h.addListener(new j58(this, (byte) 3));
            this.h.setInterpolator(d93.h);
            this.h.setDuration(420L);
            this.h.start();
            return;
        }
        this.c.setImageResource(i);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean performClick() {
        sd8 sd8Var = this.r;
        o8 o8Var = sd8Var.n1;
        if (o8Var != null && o8Var.isShowing()) {
            sd8Var.n1.d(true);
        }
        return super.performClick();
    }

    public void setIcon(int i) {
        a(i, true, false);
    }

    @Override
    public void setSelected(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.n.setVisibility(i);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
