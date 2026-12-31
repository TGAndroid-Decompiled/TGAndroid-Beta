package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class o6b extends FrameLayout {
    public static int K;
    public float H;
    public boolean I;
    public float J;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final wf0 e;
    public final ImageView f;
    public final s47 h;
    public final View n;
    public boolean r;
    public final int s;
    public ijb w;
    public boolean x;
    public ValueAnimator y;

    public o6b(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = K;
        K = i2 + 1;
        this.s = i2;
        if (i == 2) {
            wf0 wf0Var = new wf0(getContext());
            this.e = wf0Var;
            wf0Var.setLayerNum(1);
            wf0Var.setAspectFit(false);
            wf0Var.setRoundRadius(pm.M(6.0f));
            addView(wf0Var, g2i.e(26, 26, 17));
            this.n = wf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, g2i.e(24, 24, 17));
            this.n = imageView;
        } else {
            wf0 wf0Var2 = new wf0(getContext());
            this.e = wf0Var2;
            wf0Var2.setLayerNum(1);
            wf0Var2.setAspectFit(true);
            wf0Var2.setRoundRadius(pm.M(6.0f));
            addView(wf0Var2, g2i.e(26, 26, 17));
            this.n = wf0Var2;
        }
        s47 s47Var = new s47(context, (byte) 10);
        this.h = s47Var;
        s47Var.addOnLayoutChangeListener(new ml1(this, (byte) 12));
        s47Var.setLines(1);
        s47Var.setEllipsize(TextUtils.TruncateAt.END);
        s47Var.setTextSize(1, 11.0f);
        s47Var.setGravity(1);
        bwe.X(s47Var, ave.A6, null);
        addView(s47Var, g2i.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        s47Var.setVisibility(8);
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
            int i = yy9.x0;
            float f4 = 1.0f - f;
            view.setTranslationY((((pm.M(36.0f - f2) / 2.0f) - (pm.M(86.0f - f3) / 2.0f)) * f4) - (pm.M(8.0f) * f));
            view.setTranslationX(((pm.M(33.0f - f2) / 2.0f) - (pm.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            s47 s47Var = this.h;
            s47Var.setAlpha(max);
            s47Var.setTranslationY((-pm.M(40.0f)) * f4);
            s47Var.setTranslationX((-pm.M(12.0f)) * f4);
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
            layoutParams.width = pm.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = pm.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(pm.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
