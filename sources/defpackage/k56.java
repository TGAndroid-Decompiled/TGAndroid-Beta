package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k56 extends LinearLayout {
    public final TextView a;
    public final j56 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final m56 r;

    public k56(m56 m56Var, Context context) {
        super(context);
        this.r = m56Var;
        setOrientation(0);
        int i = gyb.c6;
        n46 n46Var = m56Var.r1;
        setBackground(gyb.c0(gyb.u0(i, n46Var), 2, -1));
        j56 j56Var = new j56(this, context);
        this.b = j56Var;
        addView(j56Var, l3f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = gyb.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        izb.s(imageView2, i2, n46Var, mode);
        j56Var.addView(this.c, l3f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        izb.s(this.d, i2, n46Var, mode);
        this.d.setVisibility(8);
        j56Var.addView(this.d, l3f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        izb.X(textView, i2, n46Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, l3f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        izb.s(imageView4, gyb.b7, n46Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, l3f.o(50, -1));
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
            this.h.addListener(new sx4(this, (byte) 17));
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
        m56 m56Var = this.r;
        o8 o8Var = m56Var.s1;
        if (o8Var != null && o8Var.isShowing()) {
            m56Var.s1.d(true);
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
