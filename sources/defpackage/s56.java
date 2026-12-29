package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class s56 extends LinearLayout {
    public final TextView a;
    public final r56 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final u56 r;

    public s56(u56 u56Var, Context context) {
        super(context);
        this.r = u56Var;
        setOrientation(0);
        int i = yle.c6;
        v46 v46Var = u56Var.v1;
        setBackground(yle.d0(yle.u0(i, v46Var), 2, -1));
        r56 r56Var = new r56(this, context);
        this.b = r56Var;
        addView(r56Var, euh.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = yle.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ane.s(imageView2, i2, v46Var, mode);
        r56Var.addView(this.c, euh.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        ane.s(this.d, i2, v46Var, mode);
        this.d.setVisibility(8);
        r56Var.addView(this.d, euh.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, i2, v46Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, euh.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        ane.s(imageView4, yle.b7, v46Var, PorterDuff.Mode.MULTIPLY);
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
            ofFloat.addUpdateListener(new e40(this, z, (byte) 4));
            this.h.addListener(new ui4(this, (byte) 20));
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
        u56 u56Var = this.r;
        m8 m8Var = u56Var.w1;
        if (m8Var != null && m8Var.isShowing()) {
            u56Var.w1.d(true);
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
