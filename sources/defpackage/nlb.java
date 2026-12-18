package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class nlb extends FrameLayout {
    public static int K;
    public float H;
    public boolean I;
    public float J;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final xf0 e;
    public final ImageView f;
    public final ch9 h;
    public final View n;
    public boolean r;
    public final int s;
    public oyb w;
    public boolean x;
    public ValueAnimator y;

    public nlb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = K;
        K = i2 + 1;
        this.s = i2;
        if (i == 2) {
            xf0 xf0Var = new xf0(getContext());
            this.e = xf0Var;
            xf0Var.setLayerNum(1);
            xf0Var.setAspectFit(false);
            xf0Var.setRoundRadius(cm.M(6.0f));
            addView(xf0Var, zdf.e(26, 26, 17));
            this.n = xf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, zdf.e(24, 24, 17));
            this.n = imageView;
        } else {
            xf0 xf0Var2 = new xf0(getContext());
            this.e = xf0Var2;
            xf0Var2.setLayerNum(1);
            xf0Var2.setAspectFit(true);
            xf0Var2.setRoundRadius(cm.M(6.0f));
            addView(xf0Var2, zdf.e(26, 26, 17));
            this.n = xf0Var2;
        }
        ch9 ch9Var = new ch9(context, (byte) 5);
        this.h = ch9Var;
        ch9Var.addOnLayoutChangeListener(new xm1(this, (byte) 12));
        ch9Var.setLines(1);
        ch9Var.setEllipsize(TextUtils.TruncateAt.END);
        ch9Var.setTextSize(1, 11.0f);
        ch9Var.setGravity(1);
        m7c.X(ch9Var, j6c.A6, null);
        addView(ch9Var, zdf.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        ch9Var.setVisibility(8);
    }

    public final void a(float f) {
        float f2;
        float f3;
        byte b = this.a;
        if (b == 2) {
            return;
        }
        boolean z = this.r;
        View view = this.n;
        if (z) {
            if (b == 1) {
                f2 = 24.0f;
                f3 = 38.0f;
            } else {
                f2 = 26.0f;
                f3 = 44.0f;
            }
            int i = nba.x0;
            float f4 = 1.0f - f;
            view.setTranslationY((((cm.M(36.0f - f2) / 2.0f) - (cm.M(86.0f - f3) / 2.0f)) * f4) - (cm.M(8.0f) * f));
            view.setTranslationX(((cm.M(33.0f - f2) / 2.0f) - (cm.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            ch9 ch9Var = this.h;
            ch9Var.setAlpha(max);
            ch9Var.setTranslationY((-cm.M(40.0f)) * f4);
            ch9Var.setTranslationX((-cm.M(12.0f)) * f4);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            float f5 = ((f2 / f3) * f4) + f;
            view.setScaleX(f5);
            view.setScaleY(f5);
            return;
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public float getTextWidth() {
        return this.J;
    }

    public void setExpanded(boolean z) {
        float f;
        float f2;
        float f3;
        int i;
        byte b = this.a;
        if (b != 2) {
            this.r = z;
            if (b == 1) {
                f = 24.0f;
                f2 = 38.0f;
            } else {
                f = 26.0f;
                f2 = 44.0f;
            }
            View view = this.n;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f3 = f2;
            } else {
                f3 = f;
            }
            layoutParams.width = cm.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = cm.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(cm.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
