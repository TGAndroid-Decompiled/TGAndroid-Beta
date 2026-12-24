package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class hpa extends FrameLayout {
    public final View a;
    public final xxa b;
    public final xxa c;
    public final g19 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final tpa r;

    public hpa(tpa tpaVar, Context context) {
        super(context);
        this.r = tpaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = p0c.I5;
        int i2 = tpa.P2;
        Drawable Z = p0c.Z(M, p0c.u0(i, tpaVar.H0));
        n1c M2 = r1c.M(i);
        k0c k0cVar = tpaVar.H0;
        view.setBackground(Z);
        r1c.j(view, Z, M2, null, k0cVar);
        addView(view, o6f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        g19 g19Var = new g19((byte) 8, context, this);
        this.d = g19Var;
        addView(g19Var, o6f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        int i3 = p0c.Wg;
        r1c.W(xxaVar, i3, tpaVar.H0);
        xxaVar.setTextSize(13);
        xxaVar.setLeftDrawable(2131232410);
        xxaVar.l(wi6.M0(2131742848, null), false);
        xxaVar.setGravity(17);
        addView(xxaVar, o6f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        xxaVar.setOnClickListener(new View.OnClickListener(this) {
            public final hpa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hpa hpaVar = this.b;
                switch (b) {
                    case 0:
                        hpaVar.a(0);
                        return;
                    default:
                        hpaVar.a(1);
                        return;
                }
            }
        });
        xxa xxaVar2 = new xxa(context);
        this.b = xxaVar2;
        r1c.W(xxaVar2, i3, tpaVar.H0);
        xxaVar2.setTextSize(13);
        xxaVar2.setLeftDrawable(2131232411);
        xxaVar2.l(wi6.M0(2131742847, null), false);
        xxaVar2.setGravity(17);
        addView(xxaVar2, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        xxaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final hpa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hpa hpaVar = this.b;
                switch (b) {
                    case 0:
                        hpaVar.a(0);
                        return;
                    default:
                        hpaVar.a(1);
                        return;
                }
            }
        });
    }

    public final void a(int i) {
        float measuredWidth;
        if (this.e == i) {
            return;
        }
        this.e = i;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f = animatorSet2;
        boolean z = this.e;
        g19 g19Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = g19Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(g19Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(a73.g);
        this.f.addListener(new o29(this, (byte) 20));
        this.f.start();
        this.r.R0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - bm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = bm.M(14.0f) + size;
        g19 g19Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) g19Var.getLayoutParams();
        layoutParams2.width = size;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!this.e) {
            f = 0.0f;
        } else {
            f = layoutParams2.width;
        }
        g19Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
