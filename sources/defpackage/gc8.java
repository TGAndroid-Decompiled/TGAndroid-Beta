package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gc8 extends LinearLayout {
    public final TextView a;
    public final fc8 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final ic8 r;

    public gc8(ic8 ic8Var, Context context) {
        super(context);
        this.r = ic8Var;
        setOrientation(0);
        int i = j6c.c6;
        yv5 yv5Var = ic8Var.k1;
        setBackground(j6c.c0(j6c.u0(i, yv5Var), 2, -1));
        fc8 fc8Var = new fc8(this, context);
        this.b = fc8Var;
        addView(fc8Var, zdf.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = j6c.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        m7c.s(imageView2, i2, yv5Var, mode);
        fc8Var.addView(this.c, zdf.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        m7c.s(this.d, i2, yv5Var, mode);
        this.d.setVisibility(8);
        fc8Var.addView(this.d, zdf.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, i2, yv5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, zdf.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232412);
        imageView4.setScaleType(scaleType);
        m7c.s(imageView4, j6c.b7, yv5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, zdf.o(50, -1));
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
            ofFloat.addUpdateListener(new u30((byte) 7, this, z));
            this.h.addListener(new ra8(this, (byte) 1));
            this.h.setInterpolator(i83.h);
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
        ic8 ic8Var = this.r;
        o8 o8Var = ic8Var.l1;
        if (o8Var != null && o8Var.isShowing()) {
            ic8Var.l1.d(true);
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
