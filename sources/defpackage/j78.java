package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class j78 extends LinearLayout {
    public final TextView a;
    public final i78 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final l78 r;

    public j78(l78 l78Var, Context context) {
        super(context);
        this.r = l78Var;
        setOrientation(0);
        int i = p0c.c6;
        rr5 rr5Var = l78Var.j1;
        setBackground(p0c.d0(p0c.u0(i, rr5Var), 2, -1));
        i78 i78Var = new i78(this, context);
        this.b = i78Var;
        addView(i78Var, o6f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = p0c.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        r1c.s(imageView2, i2, rr5Var, mode);
        i78Var.addView(this.c, o6f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        r1c.s(this.d, i2, rr5Var, mode);
        this.d.setVisibility(8);
        i78Var.addView(this.d, o6f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, i2, rr5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, o6f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232412);
        imageView4.setScaleType(scaleType);
        r1c.s(imageView4, p0c.b7, rr5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, o6f.o(50, -1));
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
            this.h.addListener(new t58(this, (byte) 1));
            this.h.setInterpolator(a73.h);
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
        l78 l78Var = this.r;
        o8 o8Var = l78Var.k1;
        if (o8Var != null && o8Var.isShowing()) {
            l78Var.k1.d(true);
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
