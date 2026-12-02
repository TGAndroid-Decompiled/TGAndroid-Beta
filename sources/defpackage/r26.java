package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class r26 extends LinearLayout {
    public final TextView a;
    public final q26 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final t26 r;

    public r26(t26 t26Var, Context context) {
        super(context);
        this.r = t26Var;
        setOrientation(0);
        int i = xtb.i6;
        u16 u16Var = t26Var.K1;
        setBackground(xtb.f0(xtb.v0(i, u16Var), 2, -1));
        q26 q26Var = new q26(this, context);
        this.b = q26Var;
        addView(q26Var, tye.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = xtb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        vub.s(imageView2, i2, u16Var, mode);
        q26Var.addView(this.c, tye.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        vub.s(this.d, i2, u16Var, mode);
        this.d.setVisibility(8);
        q26Var.addView(this.d, tye.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        vub.X(textView, i2, u16Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, tye.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        vub.s(imageView4, xtb.h7, u16Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, tye.o(50, -1));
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
            ofFloat.addUpdateListener(new a30((byte) 4, this, z));
            this.h.addListener(new ae5(this, (byte) 10));
            this.h.setInterpolator(j63.h);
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
        t26 t26Var = this.r;
        m8 m8Var = t26Var.L1;
        if (m8Var != null && m8Var.isShowing()) {
            t26Var.L1.d(true);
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
