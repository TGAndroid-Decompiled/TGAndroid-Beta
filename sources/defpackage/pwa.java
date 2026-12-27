package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class pwa extends FrameLayout {
    public final View a;
    public final i5b b;
    public final i5b c;
    public final u79 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final bxa r;

    public pwa(bxa bxaVar, Context context) {
        super(context);
        this.r = bxaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = an.M(18.0f);
        int i = ord.I5;
        int i2 = bxa.S2;
        Drawable Z = ord.Z(M, ord.u0(i, bxaVar.K0));
        msd M2 = qsd.M(i);
        krd krdVar = bxaVar.K0;
        view.setBackground(Z);
        qsd.j(view, Z, M2, null, krdVar);
        addView(view, tzg.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        u79 u79Var = new u79((byte) 8, context, this);
        this.d = u79Var;
        addView(u79Var, tzg.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        int i3 = ord.Wg;
        qsd.W(i5bVar, i3, bxaVar.K0);
        i5bVar.setTextSize(13);
        i5bVar.setLeftDrawable(2131232411);
        i5bVar.l(qo6.M0(2131742820, null), false);
        i5bVar.setGravity(17);
        addView(i5bVar, tzg.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        i5bVar.setOnClickListener(new View.OnClickListener(this) {
            public final pwa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pwa pwaVar = this.b;
                switch (b) {
                    case 0:
                        pwaVar.a(0);
                        return;
                    default:
                        pwaVar.a(1);
                        return;
                }
            }
        });
        i5b i5bVar2 = new i5b(context);
        this.b = i5bVar2;
        qsd.W(i5bVar2, i3, bxaVar.K0);
        i5bVar2.setTextSize(13);
        i5bVar2.setLeftDrawable(2131232412);
        i5bVar2.l(qo6.M0(2131742819, null), false);
        i5bVar2.setGravity(17);
        addView(i5bVar2, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        i5bVar2.setOnClickListener(new View.OnClickListener(this) {
            public final pwa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pwa pwaVar = this.b;
                switch (b) {
                    case 0:
                        pwaVar.a(0);
                        return;
                    default:
                        pwaVar.a(1);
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
        u79 u79Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = u79Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(u79Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(d93.g);
        this.f.addListener(new e59(this, (byte) 23));
        this.f.start();
        this.r.R0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - an.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = an.M(14.0f) + size;
        u79 u79Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) u79Var.getLayoutParams();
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
        u79Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
