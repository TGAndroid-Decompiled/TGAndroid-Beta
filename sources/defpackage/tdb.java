package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class tdb extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final mf0 e;
    public final ImageView f;
    public final fa9 h;
    public final View n;
    public boolean r;
    public final int s;
    public lqb w;
    public boolean x;
    public ValueAnimator y;

    public tdb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            mf0 mf0Var = new mf0(getContext());
            this.e = mf0Var;
            mf0Var.setLayerNum(1);
            mf0Var.setAspectFit(false);
            mf0Var.setRoundRadius(bm.M(6.0f));
            addView(mf0Var, j3f.e(26, 26, 17));
            this.n = mf0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, j3f.e(24, 24, 17));
            this.n = imageView;
        } else {
            mf0 mf0Var2 = new mf0(getContext());
            this.e = mf0Var2;
            mf0Var2.setLayerNum(1);
            mf0Var2.setAspectFit(true);
            mf0Var2.setRoundRadius(bm.M(6.0f));
            addView(mf0Var2, j3f.e(26, 26, 17));
            this.n = mf0Var2;
        }
        fa9 fa9Var = new fa9(context, (byte) 5);
        this.h = fa9Var;
        fa9Var.addOnLayoutChangeListener(new bm1(this, (byte) 12));
        fa9Var.setLines(1);
        fa9Var.setEllipsize(TextUtils.TruncateAt.END);
        fa9Var.setTextSize(1, 11.0f);
        fa9Var.setGravity(1);
        gzb.X(fa9Var, eyb.A6, null);
        addView(fa9Var, j3f.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        fa9Var.setVisibility(8);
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
            int i = v3a.u0;
            float f4 = 1.0f - f;
            view.setTranslationY((((bm.M(36.0f - f2) / 2.0f) - (bm.M(86.0f - f3) / 2.0f)) * f4) - (bm.M(8.0f) * f));
            view.setTranslationX(((bm.M(33.0f - f2) / 2.0f) - (bm.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            fa9 fa9Var = this.h;
            fa9Var.setAlpha(max);
            fa9Var.setTranslationY((-bm.M(40.0f)) * f4);
            fa9Var.setTranslationX((-bm.M(12.0f)) * f4);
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
            layoutParams.width = bm.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = bm.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(bm.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
