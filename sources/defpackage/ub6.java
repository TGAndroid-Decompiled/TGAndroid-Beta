package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ub6 extends LinearLayout {
    public final TextView a;
    public final tb6 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final wb6 r;

    public ub6(wb6 wb6Var, Context context) {
        super(context);
        this.r = wb6Var;
        setOrientation(0);
        int i = d7c.c6;
        wa6 wa6Var = wb6Var.v1;
        setBackground(d7c.d0(d7c.u0(i, wa6Var), 2, -1));
        tb6 tb6Var = new tb6(this, context);
        this.b = tb6Var;
        addView(tb6Var, eff.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = d7c.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        f8c.s(imageView2, i2, wa6Var, mode);
        tb6Var.addView(this.c, eff.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        f8c.s(this.d, i2, wa6Var, mode);
        this.d.setVisibility(8);
        tb6Var.addView(this.d, eff.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        f8c.X(textView, i2, wa6Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, eff.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, d7c.b7, wa6Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, eff.o(50, -1));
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
            ofFloat.addUpdateListener(new v40((byte) 4, this, z));
            this.h.addListener(new qo4(this, (byte) 19));
            this.h.setInterpolator(k93.h);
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
        wb6 wb6Var = this.r;
        o8 o8Var = wb6Var.w1;
        if (o8Var != null && o8Var.isShowing()) {
            wb6Var.w1.d(true);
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
