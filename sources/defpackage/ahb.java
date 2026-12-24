package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ahb extends FrameLayout implements h0c {
    public fzb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public sl4 J;
    public float K;
    public boolean L;
    public qf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public g19 f;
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
        int i2 = p0c.Ej;
        if (i != p0c.v0(null, i2, false)) {
            this.y = p0c.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(bm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(bm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), fp2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(bm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(p0c.I(bm.M(10.0f), fp2.p(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(bm.M(6.0f));
        }
        r1c.X(this.E.getTextView(), p0c.A6, null);
        r1c.h(p0c.X6, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sl4 sl4Var = this.J;
        if (sl4Var != null) {
            sl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) sl4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sl4 sl4Var = this.J;
        if (sl4Var != null) {
            sl4Var.a = false;
            ((AnimatorSet) sl4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != p0c.v0(null, p0c.Ej, false)) {
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
