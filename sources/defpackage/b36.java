package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class b36 extends LinearLayout {
    public final TextView a;
    public final a36 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final d36 r;

    public b36(d36 d36Var, Context context) {
        super(context);
        this.r = d36Var;
        setOrientation(0);
        int i = lvb.i6;
        e26 e26Var = d36Var.K1;
        setBackground(lvb.f0(lvb.v0(i, e26Var), 2, -1));
        a36 a36Var = new a36(this, context);
        this.b = a36Var;
        addView(a36Var, j0f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = lvb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        jwb.s(imageView2, i2, e26Var, mode);
        a36Var.addView(this.c, j0f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        jwb.s(this.d, i2, e26Var, mode);
        this.d.setVisibility(8);
        a36Var.addView(this.d, j0f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        jwb.X(textView, i2, e26Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, j0f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, lvb.h7, e26Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, j0f.o(50, -1));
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
            ofFloat.addUpdateListener(new b30((byte) 4, this, z));
            this.h.addListener(new sw4(this, (byte) 14));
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
        d36 d36Var = this.r;
        n8 n8Var = d36Var.L1;
        if (n8Var != null && n8Var.isShowing()) {
            d36Var.L1.d(true);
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
