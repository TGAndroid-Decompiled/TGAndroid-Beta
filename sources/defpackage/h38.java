package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class h38 extends LinearLayout {
    public final TextView a;
    public final g38 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final j38 r;

    public h38(j38 j38Var, Context context) {
        super(context);
        this.r = j38Var;
        setOrientation(0);
        int i = lvb.i6;
        xo5 xo5Var = j38Var.A1;
        setBackground(lvb.f0(lvb.v0(i, xo5Var), 2, -1));
        g38 g38Var = new g38(this, context);
        this.b = g38Var;
        addView(g38Var, j0f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = lvb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        jwb.s(imageView2, i2, xo5Var, mode);
        g38Var.addView(this.c, j0f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        jwb.s(this.d, i2, xo5Var, mode);
        this.d.setVisibility(8);
        g38Var.addView(this.d, j0f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        jwb.X(textView, i2, xo5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, j0f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, lvb.h7, xo5Var, PorterDuff.Mode.MULTIPLY);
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
            ofFloat.addUpdateListener(new b30((byte) 7, this, z));
            this.h.addListener(new sw4(this, (byte) 28));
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
        j38 j38Var = this.r;
        n8 n8Var = j38Var.B1;
        if (n8Var != null && n8Var.isShowing()) {
            j38Var.B1.d(true);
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
