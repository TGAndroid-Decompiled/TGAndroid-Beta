package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class s8b extends FrameLayout {
    public static int H;
    public float E;
    public boolean F;
    public float G;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final ne0 e;
    public final ImageView f;
    public final p59 h;
    public final View n;
    public boolean r;
    public final int s;
    public flb w;
    public boolean x;
    public ValueAnimator y;

    public s8b(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = H;
        H = i2 + 1;
        this.s = i2;
        if (i == 2) {
            ne0 ne0Var = new ne0(getContext());
            this.e = ne0Var;
            ne0Var.setLayerNum(1);
            ne0Var.setAspectFit(false);
            ne0Var.setRoundRadius(gl.M(6.0f));
            addView(ne0Var, rxe.e(26, 26, 17));
            this.n = ne0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, rxe.e(24, 24, 17));
            this.n = imageView;
        } else {
            ne0 ne0Var2 = new ne0(getContext());
            this.e = ne0Var2;
            ne0Var2.setLayerNum(1);
            ne0Var2.setAspectFit(true);
            ne0Var2.setRoundRadius(gl.M(6.0f));
            addView(ne0Var2, rxe.e(26, 26, 17));
            this.n = ne0Var2;
        }
        p59 p59Var = new p59(context, (byte) 5);
        this.h = p59Var;
        p59Var.addOnLayoutChangeListener(new dl1(this, (byte) 9));
        p59Var.setLines(1);
        p59Var.setEllipsize(TextUtils.TruncateAt.END);
        p59Var.setTextSize(1, 11.0f);
        p59Var.setGravity(1);
        xtb.X(p59Var, zsb.G6, null);
        addView(p59Var, rxe.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        p59Var.setVisibility(8);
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
            int i = nz9.u0;
            float f4 = 1.0f - f;
            view.setTranslationY((((gl.M(36.0f - f2) / 2.0f) - (gl.M(86.0f - f3) / 2.0f)) * f4) - (gl.M(8.0f) * f));
            view.setTranslationX(((gl.M(33.0f - f2) / 2.0f) - (gl.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            p59 p59Var = this.h;
            p59Var.setAlpha(max);
            p59Var.setTranslationY((-gl.M(40.0f)) * f4);
            p59Var.setTranslationX((-gl.M(12.0f)) * f4);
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
