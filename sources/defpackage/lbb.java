package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class lbb extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final gf0 e;
    public final ImageView f;
    public final e89 h;
    public final View n;
    public boolean r;
    public final int s;
    public xnb w;
    public boolean x;
    public ValueAnimator y;

    public lbb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            gf0 gf0Var = new gf0(getContext());
            this.e = gf0Var;
            gf0Var.setLayerNum(1);
            gf0Var.setAspectFit(false);
            gf0Var.setRoundRadius(ul.M(6.0f));
            addView(gf0Var, n0f.e(26, 26, 17));
            this.n = gf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, n0f.e(24, 24, 17));
            this.n = imageView;
        } else {
            gf0 gf0Var2 = new gf0(getContext());
            this.e = gf0Var2;
            gf0Var2.setLayerNum(1);
            gf0Var2.setAspectFit(true);
            gf0Var2.setRoundRadius(ul.M(6.0f));
            addView(gf0Var2, n0f.e(26, 26, 17));
            this.n = gf0Var2;
        }
        e89 e89Var = new e89(context, (byte) 5);
        this.h = e89Var;
        e89Var.addOnLayoutChangeListener(new wl1(this, (byte) 11));
        e89Var.setLines(1);
        e89Var.setEllipsize(TextUtils.TruncateAt.END);
        e89Var.setTextSize(1, 11.0f);
        e89Var.setGravity(1);
        qwb.X(e89Var, svb.G6, null);
        addView(e89Var, n0f.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        e89Var.setVisibility(8);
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
            int i = z1a.u0;
            float f4 = 1.0f - f;
            view.setTranslationY((((ul.M(36.0f - f2) / 2.0f) - (ul.M(86.0f - f3) / 2.0f)) * f4) - (ul.M(8.0f) * f));
            view.setTranslationX(((ul.M(33.0f - f2) / 2.0f) - (ul.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            e89 e89Var = this.h;
            e89Var.setAlpha(max);
            e89Var.setTranslationY((-ul.M(40.0f)) * f4);
            e89Var.setTranslationX((-ul.M(12.0f)) * f4);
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
            layoutParams.width = ul.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = ul.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(ul.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
