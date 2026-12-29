package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class o78 extends LinearLayout {
    public final TextView a;
    public final n78 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final q78 r;

    public o78(q78 q78Var, Context context) {
        super(context);
        this.r = q78Var;
        setOrientation(0);
        int i = yle.c6;
        jr5 jr5Var = q78Var.m1;
        setBackground(yle.d0(yle.u0(i, jr5Var), 2, -1));
        n78 n78Var = new n78(this, context);
        this.b = n78Var;
        addView(n78Var, euh.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = yle.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ane.s(imageView2, i2, jr5Var, mode);
        n78Var.addView(this.c, euh.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        ane.s(this.d, i2, jr5Var, mode);
        this.d.setVisibility(8);
        n78Var.addView(this.d, euh.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, i2, jr5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, euh.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        ane.s(imageView4, yle.b7, jr5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, euh.o(50, -1));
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
            ofFloat.addUpdateListener(new e40(this, z, (byte) 7));
            this.h.addListener(new my7(this, (byte) 4));
            this.h.setInterpolator(i63.h);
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
        q78 q78Var = this.r;
        m8 m8Var = q78Var.n1;
        if (m8Var != null && m8Var.isShowing()) {
            q78Var.n1.d(true);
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
