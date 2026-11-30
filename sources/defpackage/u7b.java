package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class u7b extends FrameLayout implements hqb {
    public gpb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public si4 J;
    public float K;
    public boolean L;
    public he1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public vs8 f;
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
        int i2 = pqb.Mj;
        if (i != pqb.w0(null, i2, false)) {
            this.y = pqb.w0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(gl.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(gl.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), en2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(gl.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), en2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(gl.M(6.0f));
        }
        nrb.X(this.E.getTextView(), pqb.G6, null);
        nrb.h(pqb.d7, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        si4 si4Var = this.J;
        if (si4Var != null) {
            si4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) si4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        si4 si4Var = this.J;
        if (si4Var != null) {
            si4Var.a = false;
            ((AnimatorSet) si4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != pqb.w0(null, pqb.Mj, false)) {
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
