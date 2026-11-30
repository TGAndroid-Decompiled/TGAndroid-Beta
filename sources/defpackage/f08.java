package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class f08 extends LinearLayout {
    public final TextView a;
    public final e08 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final h08 r;

    public f08(h08 h08Var, Context context) {
        super(context);
        this.r = h08Var;
        setOrientation(0);
        int i = xrb.i6;
        xm5 xm5Var = h08Var.w1;
        setBackground(xrb.f0(xrb.v0(i, xm5Var), 2, -1));
        e08 e08Var = new e08(this, context);
        this.b = e08Var;
        addView(e08Var, rwe.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = xrb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        vsb.s(imageView2, i2, xm5Var, mode);
        e08Var.addView(this.c, rwe.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        vsb.s(this.d, i2, xm5Var, mode);
        this.d.setVisibility(8);
        e08Var.addView(this.d, rwe.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        vsb.X(textView, i2, xm5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, rwe.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        vsb.s(imageView4, xrb.h7, xm5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, rwe.o(50, -1));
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
            ofFloat.addUpdateListener(new d20((byte) 7, this, z));
            this.h.addListener(new cf5(this, (byte) 22));
            this.h.setInterpolator(v43.h);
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
        h08 h08Var = this.r;
        m8 m8Var = h08Var.x1;
        if (m8Var != null && m8Var.isShowing()) {
            h08Var.x1.d(true);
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
