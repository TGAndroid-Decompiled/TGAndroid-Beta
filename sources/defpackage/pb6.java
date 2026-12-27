package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pb6 extends LinearLayout {
    public final TextView a;
    public final ob6 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final rb6 r;

    public pb6(rb6 rb6Var, Context context) {
        super(context);
        this.r = rb6Var;
        setOrientation(0);
        int i = ord.c6;
        ra6 ra6Var = rb6Var.v1;
        setBackground(ord.d0(ord.u0(i, ra6Var), 2, -1));
        ob6 ob6Var = new ob6(this, context);
        this.b = ob6Var;
        addView(ob6Var, tzg.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = ord.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        qsd.s(imageView2, i2, ra6Var, mode);
        ob6Var.addView(this.c, tzg.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        qsd.s(this.d, i2, ra6Var, mode);
        this.d.setVisibility(8);
        ob6Var.addView(this.d, tzg.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, i2, ra6Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, tzg.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        qsd.s(imageView4, ord.b7, ra6Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, tzg.o(50, -1));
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
            ofFloat.addUpdateListener(new t40((byte) 4, this, z));
            this.h.addListener(new jo4(this, (byte) 19));
            this.h.setInterpolator(d93.h);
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
        rb6 rb6Var = this.r;
        o8 o8Var = rb6Var.w1;
        if (o8Var != null && o8Var.isShowing()) {
            rb6Var.w1.d(true);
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
