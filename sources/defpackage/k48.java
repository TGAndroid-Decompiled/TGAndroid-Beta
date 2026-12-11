package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k48 extends LinearLayout {
    public final TextView a;
    public final i48 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final m48 r;

    public k48(m48 m48Var, Context context) {
        super(context);
        this.r = m48Var;
        setOrientation(0);
        int i = jwb.i6;
        gq5 gq5Var = m48Var.g1;
        setBackground(jwb.f0(jwb.w0(i, gq5Var), 2, -1));
        i48 i48Var = new i48(this, context);
        this.b = i48Var;
        addView(i48Var, b1f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = jwb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        hxb.s(imageView2, i2, gq5Var, mode);
        i48Var.addView(this.c, b1f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        hxb.s(this.d, i2, gq5Var, mode);
        this.d.setVisibility(8);
        i48Var.addView(this.d, b1f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        hxb.X(textView, i2, gq5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, b1f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        hxb.s(imageView4, jwb.h7, gq5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, b1f.o(50, -1));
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
            ofFloat.addUpdateListener(new k30((byte) 7, this, z));
            this.h.addListener(new j48(this, (byte) 0));
            this.h.setInterpolator(r63.h);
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
        m48 m48Var = this.r;
        o8 o8Var = m48Var.h1;
        if (o8Var != null && o8Var.isShowing()) {
            m48Var.h1.d(true);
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
