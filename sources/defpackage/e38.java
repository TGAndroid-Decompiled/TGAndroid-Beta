package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class e38 extends LinearLayout {
    public final TextView a;
    public final d38 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final g38 r;

    public e38(g38 g38Var, Context context) {
        super(context);
        this.r = g38Var;
        setOrientation(0);
        int i = ave.c6;
        do5 do5Var = g38Var.m1;
        setBackground(ave.d0(ave.u0(i, do5Var), 2, -1));
        d38 d38Var = new d38(this, context);
        this.b = d38Var;
        addView(d38Var, g2i.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = ave.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        bwe.s(imageView2, i2, do5Var, mode);
        d38Var.addView(this.c, g2i.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        bwe.s(this.d, i2, do5Var, mode);
        this.d.setVisibility(8);
        d38Var.addView(this.d, g2i.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, i2, do5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, g2i.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, ave.b7, do5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, g2i.o(50, -1));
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
            ofFloat.addUpdateListener(new z30(this, z, (byte) 7));
            this.h.addListener(new eu7(this, (byte) 4));
            this.h.setInterpolator(t43.h);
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
        g38 g38Var = this.r;
        o8 o8Var = g38Var.n1;
        if (o8Var != null && o8Var.isShowing()) {
            g38Var.n1.d(true);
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
