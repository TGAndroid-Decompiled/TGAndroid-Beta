package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class gfb extends FrameLayout implements zxb {
    public ywb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public wl4 J;
    public float K;
    public boolean L;
    public tf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public sz8 f;
    public TextView h;
    public TextView n;
    public TextView r;
    public TextView s;
    public TextView w;
    public View x;
    public int y;

    @Override
    public final void invalidate() {
        TextView textView = this.s;
        TextView textView2 = this.r;
        TextView textView3 = this.n;
        TextView textView4 = this.h;
        super.invalidate();
        this.f.invalidate();
        int i = this.y;
        int i2 = gyb.Ej;
        if (i != gyb.v0(null, i2, false)) {
            this.y = gyb.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(bm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(bm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), hp2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(bm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(gyb.H(bm.M(10.0f), hp2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(bm.M(6.0f));
        }
        izb.X(this.E.getTextView(), gyb.A6, null);
        izb.h(gyb.X6, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wl4 wl4Var = this.J;
        if (wl4Var != null) {
            wl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) wl4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wl4 wl4Var = this.J;
        if (wl4Var != null) {
            wl4Var.a = false;
            ((AnimatorSet) wl4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != gyb.v0(null, gyb.Ej, false)) {
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
