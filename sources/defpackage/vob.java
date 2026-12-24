package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class vob extends FrameLayout implements e8c {
    public b7c H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public vq4 M;
    public float N;
    public boolean O;
    public jh1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public x79 f;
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
        int i2 = l8c.Ej;
        if (i != l8c.v0(null, i2, false)) {
            this.y = l8c.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(cn.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(cn.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), or2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(cn.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), or2.p(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(cn.M(6.0f));
        }
        n9c.X(this.H.getTextView(), l8c.A6, null);
        n9c.h(l8c.X6, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vq4 vq4Var = this.M;
        if (vq4Var != null) {
            vq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) vq4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vq4 vq4Var = this.M;
        if (vq4Var != null) {
            vq4Var.a = false;
            ((AnimatorSet) vq4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != l8c.v0(null, l8c.Ej, false)) {
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
