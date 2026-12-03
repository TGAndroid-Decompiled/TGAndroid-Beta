package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class a28 extends LinearLayout {
    public final TextView a;
    public final z18 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final c28 r;

    public a28(c28 c28Var, Context context) {
        super(context);
        this.r = c28Var;
        setOrientation(0);
        int i = wtb.i6;
        qo5 qo5Var = c28Var.A1;
        setBackground(wtb.f0(wtb.v0(i, qo5Var), 2, -1));
        z18 z18Var = new z18(this, context);
        this.b = z18Var;
        addView(z18Var, sye.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = wtb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        uub.s(imageView2, i2, qo5Var, mode);
        z18Var.addView(this.c, sye.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        uub.s(this.d, i2, qo5Var, mode);
        this.d.setVisibility(8);
        z18Var.addView(this.d, sye.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        uub.X(textView, i2, qo5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, sye.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, wtb.h7, qo5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, sye.o(50, -1));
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
            ofFloat.addUpdateListener(new b30((byte) 7, this, z));
            this.h.addListener(new be5(this, (byte) 24));
            this.h.setInterpolator(k63.h);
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
        c28 c28Var = this.r;
        m8 m8Var = c28Var.B1;
        if (m8Var != null && m8Var.isShowing()) {
            c28Var.B1.d(true);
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
