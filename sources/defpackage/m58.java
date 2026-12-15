package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class m58 extends LinearLayout {
    public final TextView a;
    public final l58 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final o58 r;

    public m58(o58 o58Var, Context context) {
        super(context);
        this.r = o58Var;
        setOrientation(0);
        int i = vxb.c6;
        br5 br5Var = o58Var.h1;
        setBackground(vxb.c0(vxb.u0(i, br5Var), 2, -1));
        l58 l58Var = new l58(this, context);
        this.b = l58Var;
        addView(l58Var, x2f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = vxb.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        xyb.s(imageView2, i2, br5Var, mode);
        l58Var.addView(this.c, x2f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        xyb.s(this.d, i2, br5Var, mode);
        this.d.setVisibility(8);
        l58Var.addView(this.d, x2f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        xyb.X(textView, i2, br5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, x2f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        xyb.s(imageView4, vxb.b7, br5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, x2f.o(50, -1));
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
            this.h.addListener(new x38(this, (byte) 1));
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
        o58 o58Var = this.r;
        o8 o8Var = o58Var.i1;
        if (o8Var != null && o8Var.isShowing()) {
            o58Var.i1.d(true);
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
