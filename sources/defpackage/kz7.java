package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class kz7 extends LinearLayout {
    public final TextView a;
    public final jz7 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final mz7 r;

    public kz7(mz7 mz7Var, Context context) {
        super(context);
        this.r = mz7Var;
        setOrientation(0);
        int i = brb.i6;
        om5 om5Var = mz7Var.w1;
        setBackground(brb.f0(brb.v0(i, om5Var), 2, -1));
        jz7 jz7Var = new jz7(this, context);
        this.b = jz7Var;
        addView(jz7Var, dve.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = brb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        asb.s(imageView2, i2, om5Var, mode);
        jz7Var.addView(this.c, dve.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        asb.s(this.d, i2, om5Var, mode);
        this.d.setVisibility(8);
        jz7Var.addView(this.d, dve.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, i2, om5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, dve.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232404);
        imageView4.setScaleType(scaleType);
        asb.s(imageView4, brb.h7, om5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, dve.o(50, -1));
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
            ofFloat.addUpdateListener(new d30((byte) 7, this, z));
            this.h.addListener(new zb5(this, (byte) 24));
            this.h.setInterpolator(r53.h);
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
        mz7 mz7Var = this.r;
        m8 m8Var = mz7Var.x1;
        if (m8Var != null && m8Var.isShowing()) {
            mz7Var.x1.d(true);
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
