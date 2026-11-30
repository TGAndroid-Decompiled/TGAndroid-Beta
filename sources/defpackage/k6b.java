package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class k6b extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final de0 e;
    public final ImageView f;
    public final k39 h;
    public final View n;
    public boolean r;
    public final int s;
    public wib w;
    public boolean x;
    public ValueAnimator y;

    public k6b(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            de0 de0Var = new de0(getContext());
            this.e = de0Var;
            de0Var.setLayerNum(1);
            de0Var.setAspectFit(false);
            de0Var.setRoundRadius(gl.M(6.0f));
            addView(de0Var, que.e(26, 26, 17));
            this.n = de0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, que.e(24, 24, 17));
            this.n = imageView;
        } else {
            de0 de0Var2 = new de0(getContext());
            this.e = de0Var2;
            de0Var2.setLayerNum(1);
            de0Var2.setAspectFit(true);
            de0Var2.setRoundRadius(gl.M(6.0f));
            addView(de0Var2, que.e(26, 26, 17));
            this.n = de0Var2;
        }
        k39 k39Var = new k39(context, (byte) 5);
        this.h = k39Var;
        k39Var.addOnLayoutChangeListener(new rk1(this, (byte) 8));
        k39Var.setLines(1);
        k39Var.setEllipsize(TextUtils.TruncateAt.END);
        k39Var.setTextSize(1, 11.0f);
        k39Var.setGravity(1);
        nrb.X(k39Var, pqb.G6, null);
        addView(k39Var, que.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        k39Var.setVisibility(8);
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
            int i = hx9.u0;
            float f4 = 1.0f - f;
            view.setTranslationY((((gl.M(36.0f - f2) / 2.0f) - (gl.M(86.0f - f3) / 2.0f)) * f4) - (gl.M(8.0f) * f));
            view.setTranslationX(((gl.M(33.0f - f2) / 2.0f) - (gl.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            k39 k39Var = this.h;
            k39Var.setAlpha(max);
            k39Var.setTranslationY((-gl.M(40.0f)) * f4);
            k39Var.setTranslationX((-gl.M(12.0f)) * f4);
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
            layoutParams.width = gl.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = gl.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(gl.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
