package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class h26 extends LinearLayout {
    public final TextView a;
    public final g26 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final j26 r;

    public h26(j26 j26Var, Context context) {
        super(context);
        this.r = j26Var;
        setOrientation(0);
        int i = ave.c6;
        k16 k16Var = j26Var.v1;
        setBackground(ave.d0(ave.u0(i, k16Var), 2, -1));
        g26 g26Var = new g26(this, context);
        this.b = g26Var;
        addView(g26Var, g2i.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = ave.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        bwe.s(imageView2, i2, k16Var, mode);
        g26Var.addView(this.c, g2i.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        bwe.s(this.d, i2, k16Var, mode);
        this.d.setVisibility(8);
        g26Var.addView(this.d, g2i.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, i2, k16Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, g2i.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, ave.b7, k16Var, PorterDuff.Mode.MULTIPLY);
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
            ofFloat.addUpdateListener(new z30(this, z, (byte) 4));
            this.h.addListener(new qg4(this, (byte) 20));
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
        j26 j26Var = this.r;
        o8 o8Var = j26Var.w1;
        if (o8Var != null && o8Var.isShowing()) {
            j26Var.w1.d(true);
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
