package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b9b extends FrameLayout implements qrb {
    public oqb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public zi4 J;
    public float K;
    public boolean L;
    public he1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public eu8 f;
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
        int i2 = xrb.Mj;
        if (i != xrb.w0(null, i2, false)) {
            this.y = xrb.w0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(hl.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(hl.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), fn2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(hl.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(xrb.K(hl.M(10.0f), fn2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(hl.M(6.0f));
        }
        vsb.X(this.E.getTextView(), xrb.G6, null);
        vsb.h(xrb.d7, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zi4 zi4Var = this.J;
        if (zi4Var != null) {
            zi4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) zi4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zi4 zi4Var = this.J;
        if (zi4Var != null) {
            zi4Var.a = false;
            ((AnimatorSet) zi4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != xrb.w0(null, xrb.Mj, false)) {
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
