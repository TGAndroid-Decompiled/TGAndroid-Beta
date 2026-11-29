package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class r6b extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final df0 e;
    public final ImageView f;
    public final r39 h;
    public final View n;
    public boolean r;
    public final int s;
    public gjb w;
    public boolean x;
    public ValueAnimator y;

    public r6b(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            df0 df0Var = new df0(getContext());
            this.e = df0Var;
            df0Var.setLayerNum(1);
            df0Var.setAspectFit(false);
            df0Var.setRoundRadius(hm.L(6.0f));
            addView(df0Var, dve.e(26, 26, 17));
            this.n = df0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, dve.e(24, 24, 17));
            this.n = imageView;
        } else {
            df0 df0Var2 = new df0(getContext());
            this.e = df0Var2;
            df0Var2.setLayerNum(1);
            df0Var2.setAspectFit(true);
            df0Var2.setRoundRadius(hm.L(6.0f));
            addView(df0Var2, dve.e(26, 26, 17));
            this.n = df0Var2;
        }
        r39 r39Var = new r39(context, (byte) 5);
        this.h = r39Var;
        r39Var.addOnLayoutChangeListener(new pl1(this, (byte) 7));
        r39Var.setLines(1);
        r39Var.setEllipsize(TextUtils.TruncateAt.END);
        r39Var.setTextSize(1, 11.0f);
        r39Var.setGravity(1);
        asb.X(r39Var, brb.G6, null);
        addView(r39Var, dve.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        r39Var.setVisibility(8);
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
            int i = px9.u0;
            float f4 = 1.0f - f;
            view.setTranslationY((((hm.L(36.0f - f2) / 2.0f) - (hm.L(86.0f - f3) / 2.0f)) * f4) - (hm.L(8.0f) * f));
            view.setTranslationX(((hm.L(33.0f - f2) / 2.0f) - (hm.L(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            r39 r39Var = this.h;
            r39Var.setAlpha(max);
            r39Var.setTranslationY((-hm.L(40.0f)) * f4);
            r39Var.setTranslationX((-hm.L(12.0f)) * f4);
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
        return this.G;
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
            layoutParams.width = hm.L(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = hm.L(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(hm.L(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
