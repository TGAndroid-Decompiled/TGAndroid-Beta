package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class enb extends FrameLayout {
    public static int K;
    public float H;
    public boolean I;
    public float J;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final vg0 e;
    public final ImageView f;
    public final qi9 h;
    public final View n;
    public boolean r;
    public final int s;
    public j0c w;
    public boolean x;
    public ValueAnimator y;

    public enb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = K;
        K = i2 + 1;
        this.s = i2;
        if (i == 2) {
            vg0 vg0Var = new vg0(getContext());
            this.e = vg0Var;
            vg0Var.setLayerNum(1);
            vg0Var.setAspectFit(false);
            vg0Var.setRoundRadius(an.M(6.0f));
            addView(vg0Var, tzg.e(26, 26, 17));
            this.n = vg0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, tzg.e(24, 24, 17));
            this.n = imageView;
        } else {
            vg0 vg0Var2 = new vg0(getContext());
            this.e = vg0Var2;
            vg0Var2.setLayerNum(1);
            vg0Var2.setAspectFit(true);
            vg0Var2.setRoundRadius(an.M(6.0f));
            addView(vg0Var2, tzg.e(26, 26, 17));
            this.n = vg0Var2;
        }
        qi9 qi9Var = new qi9(context, (byte) 5);
        this.h = qi9Var;
        qi9Var.addOnLayoutChangeListener(new pn1(this, (byte) 12));
        qi9Var.setLines(1);
        qi9Var.setEllipsize(TextUtils.TruncateAt.END);
        qi9Var.setTextSize(1, 11.0f);
        qi9Var.setGravity(1);
        qsd.X(qi9Var, ord.A6, null);
        addView(qi9Var, tzg.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        qi9Var.setVisibility(8);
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
            int i = tca.x0;
            float f4 = 1.0f - f;
            view.setTranslationY((((an.M(36.0f - f2) / 2.0f) - (an.M(86.0f - f3) / 2.0f)) * f4) - (an.M(8.0f) * f));
            view.setTranslationX(((an.M(33.0f - f2) / 2.0f) - (an.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            qi9 qi9Var = this.h;
            qi9Var.setAlpha(max);
            qi9Var.setTranslationY((-an.M(40.0f)) * f4);
            qi9Var.setTranslationX((-an.M(12.0f)) * f4);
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
            layoutParams.width = an.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = an.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(an.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
