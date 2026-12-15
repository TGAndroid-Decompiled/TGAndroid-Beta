package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class h56 extends LinearLayout {
    public final TextView a;
    public final g56 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final j56 r;

    public h56(j56 j56Var, Context context) {
        super(context);
        this.r = j56Var;
        setOrientation(0);
        int i = cyb.c6;
        k46 k46Var = j56Var.r1;
        setBackground(cyb.c0(cyb.u0(i, k46Var), 2, -1));
        g56 g56Var = new g56(this, context);
        this.b = g56Var;
        addView(g56Var, h3f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = cyb.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ezb.s(imageView2, i2, k46Var, mode);
        g56Var.addView(this.c, h3f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        ezb.s(this.d, i2, k46Var, mode);
        this.d.setVisibility(8);
        g56Var.addView(this.d, h3f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        ezb.X(textView, i2, k46Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, h3f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        ezb.s(imageView4, cyb.b7, k46Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, h3f.o(50, -1));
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
            ofFloat.addUpdateListener(new k30((byte) 4, this, z));
            this.h.addListener(new px4(this, (byte) 17));
            this.h.setInterpolator(f73.h);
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
        j56 j56Var = this.r;
        o8 o8Var = j56Var.s1;
        if (o8Var != null && o8Var.isShowing()) {
            j56Var.s1.d(true);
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
