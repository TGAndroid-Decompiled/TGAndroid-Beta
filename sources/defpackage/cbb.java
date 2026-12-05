package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cbb extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final bf0 e;
    public final ImageView f;
    public final v79 h;
    public final View n;
    public boolean r;
    public final int s;
    public pnb w;
    public boolean x;
    public ValueAnimator y;

    public cbb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            bf0 bf0Var = new bf0(getContext());
            this.e = bf0Var;
            bf0Var.setLayerNum(1);
            bf0Var.setAspectFit(false);
            bf0Var.setRoundRadius(pl.M(6.0f));
            addView(bf0Var, j0f.e(26, 26, 17));
            this.n = bf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, j0f.e(24, 24, 17));
            this.n = imageView;
        } else {
            bf0 bf0Var2 = new bf0(getContext());
            this.e = bf0Var2;
            bf0Var2.setLayerNum(1);
            bf0Var2.setAspectFit(true);
            bf0Var2.setRoundRadius(pl.M(6.0f));
            addView(bf0Var2, j0f.e(26, 26, 17));
            this.n = bf0Var2;
        }
        v79 v79Var = new v79(context, (byte) 5);
        this.h = v79Var;
        v79Var.addOnLayoutChangeListener(new ql1(this, (byte) 10));
        v79Var.setLines(1);
        v79Var.setEllipsize(TextUtils.TruncateAt.END);
        v79Var.setTextSize(1, 11.0f);
        v79Var.setGravity(1);
        jwb.X(v79Var, lvb.G6, null);
        addView(v79Var, j0f.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        v79Var.setVisibility(8);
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
            int i = o1a.u0;
            float f4 = 1.0f - f;
            view.setTranslationY((((pl.M(36.0f - f2) / 2.0f) - (pl.M(86.0f - f3) / 2.0f)) * f4) - (pl.M(8.0f) * f));
            view.setTranslationX(((pl.M(33.0f - f2) / 2.0f) - (pl.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            v79 v79Var = this.h;
            v79Var.setAlpha(max);
            v79Var.setTranslationY((-pl.M(40.0f)) * f4);
            v79Var.setTranslationX((-pl.M(12.0f)) * f4);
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
            layoutParams.width = pl.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = pl.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(pl.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
