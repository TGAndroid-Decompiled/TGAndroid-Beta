package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class oob extends FrameLayout implements hrd {
    public fqd H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public mq4 M;
    public float N;
    public boolean O;
    public dh1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public u79 f;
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
        int i2 = ord.Ej;
        if (i != ord.v0(null, i2, false)) {
            this.y = ord.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(an.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(an.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), gr2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(an.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), gr2.p(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(an.M(6.0f));
        }
        qsd.X(this.H.getTextView(), ord.A6, null);
        qsd.h(ord.X6, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mq4 mq4Var = this.M;
        if (mq4Var != null) {
            mq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) mq4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mq4 mq4Var = this.M;
        if (mq4Var != null) {
            mq4Var.a = false;
            ((AnimatorSet) mq4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != ord.v0(null, ord.Ej, false)) {
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
