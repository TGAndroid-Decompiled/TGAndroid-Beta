package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class i56 extends LinearLayout {
    public final TextView a;
    public final h56 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final k56 r;

    public i56(k56 k56Var, Context context) {
        super(context);
        this.r = k56Var;
        setOrientation(0);
        int i = eyb.c6;
        l46 l46Var = k56Var.r1;
        setBackground(eyb.c0(eyb.u0(i, l46Var), 2, -1));
        h56 h56Var = new h56(this, context);
        this.b = h56Var;
        addView(h56Var, j3f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = eyb.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        gzb.s(imageView2, i2, l46Var, mode);
        h56Var.addView(this.c, j3f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        gzb.s(this.d, i2, l46Var, mode);
        this.d.setVisibility(8);
        h56Var.addView(this.d, j3f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        gzb.X(textView, i2, l46Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, j3f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        gzb.s(imageView4, eyb.b7, l46Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, j3f.o(50, -1));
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
            this.h.addListener(new qx4(this, (byte) 17));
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
        k56 k56Var = this.r;
        o8 o8Var = k56Var.s1;
        if (o8Var != null && o8Var.isShowing()) {
            k56Var.s1.d(true);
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
