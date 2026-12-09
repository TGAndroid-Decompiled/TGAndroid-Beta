package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class m46 extends LinearLayout {
    public final TextView a;
    public final l46 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final o46 r;

    public m46(o46 o46Var, Context context) {
        super(context);
        this.r = o46Var;
        setOrientation(0);
        int i = nwb.i6;
        o36 o36Var = o46Var.q1;
        setBackground(nwb.f0(nwb.w0(i, o36Var), 2, -1));
        l46 l46Var = new l46(this, context);
        this.b = l46Var;
        addView(l46Var, k1f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = nwb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        lxb.s(imageView2, i2, o36Var, mode);
        l46Var.addView(this.c, k1f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        lxb.s(this.d, i2, o36Var, mode);
        this.d.setVisibility(8);
        l46Var.addView(this.d, k1f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        lxb.X(textView, i2, o36Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, k1f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        lxb.s(imageView4, nwb.h7, o36Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, k1f.o(50, -1));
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
            ofFloat.addUpdateListener(new l30((byte) 4, this, z));
            this.h.addListener(new cx4(this, (byte) 16));
            this.h.setInterpolator(t63.h);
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
        o46 o46Var = this.r;
        o8 o8Var = o46Var.r1;
        if (o8Var != null && o8Var.isShowing()) {
            o46Var.r1.d(true);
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
