package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ocb extends FrameLayout implements evb {
    public bub E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public bl4 J;
    public float K;
    public boolean L;
    public gf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public fx8 f;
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
        int i2 = lvb.Mj;
        if (i != lvb.w0(null, i2, false)) {
            this.y = lvb.w0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(pl.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(pl.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), mo2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(pl.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), mo2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(pl.M(6.0f));
        }
        jwb.X(this.E.getTextView(), lvb.G6, null);
        jwb.h(lvb.d7, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bl4 bl4Var = this.J;
        if (bl4Var != null) {
            bl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) bl4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bl4 bl4Var = this.J;
        if (bl4Var != null) {
            bl4Var.a = false;
            ((AnimatorSet) bl4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != lvb.w0(null, lvb.Mj, false)) {
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
