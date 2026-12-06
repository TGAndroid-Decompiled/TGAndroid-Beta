package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class o38 extends LinearLayout {
    public final TextView a;
    public final n38 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final q38 r;

    public o38(q38 q38Var, Context context) {
        super(context);
        this.r = q38Var;
        setOrientation(0);
        int i = svb.i6;
        dp5 dp5Var = q38Var.g1;
        setBackground(svb.f0(svb.w0(i, dp5Var), 2, -1));
        n38 n38Var = new n38(this, context);
        this.b = n38Var;
        addView(n38Var, n0f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = svb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        qwb.s(imageView2, i2, dp5Var, mode);
        n38Var.addView(this.c, n0f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        qwb.s(this.d, i2, dp5Var, mode);
        this.d.setVisibility(8);
        n38Var.addView(this.d, n0f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        qwb.X(textView, i2, dp5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, n0f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, svb.h7, dp5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, n0f.o(50, -1));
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
            ofFloat.addUpdateListener(new g30((byte) 7, this, z));
            this.h.addListener(new xw4(this, (byte) 28));
            this.h.setInterpolator(n63.h);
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
        q38 q38Var = this.r;
        o8 o8Var = q38Var.h1;
        if (o8Var != null && o8Var.isShowing()) {
            q38Var.h1.d(true);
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
