package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class qha extends FrameLayout {
    public final View a;
    public final kpa b;
    public final kpa c;
    public final ti8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final bia r;

    public qha(bia biaVar, Context context) {
        super(context);
        this.r = biaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = pm.M(18.0f);
        int i = ave.I5;
        int i2 = bia.S2;
        Drawable Z = ave.Z(M, ave.u0(i, biaVar.K0));
        xve M2 = bwe.M(i);
        wue wueVar = biaVar.K0;
        view.setBackground(Z);
        bwe.j(view, Z, M2, null, wueVar);
        addView(view, g2i.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ti8 ti8Var = new ti8((byte) 11, context, this);
        this.d = ti8Var;
        addView(ti8Var, g2i.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        int i3 = ave.Wg;
        bwe.W(kpaVar, i3, biaVar.K0);
        kpaVar.setTextSize(13);
        kpaVar.setLeftDrawable(2131232411);
        kpaVar.l(rf6.M0(2131742783, null), false);
        kpaVar.setGravity(17);
        addView(kpaVar, g2i.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        kpaVar.setOnClickListener(new View.OnClickListener(this) {
            public final qha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qha qhaVar = this.b;
                switch (b) {
                    case 0:
                        qhaVar.a(0);
                        return;
                    default:
                        qhaVar.a(1);
                        return;
                }
            }
        });
        kpa kpaVar2 = new kpa(context);
        this.b = kpaVar2;
        bwe.W(kpaVar2, i3, biaVar.K0);
        kpaVar2.setTextSize(13);
        kpaVar2.setLeftDrawable(2131232412);
        kpaVar2.l(rf6.M0(2131742782, null), false);
        kpaVar2.setGravity(17);
        addView(kpaVar2, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        kpaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final qha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qha qhaVar = this.b;
                switch (b) {
                    case 0:
                        qhaVar.a(0);
                        return;
                    default:
                        qhaVar.a(1);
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
        ti8 ti8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = ti8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ti8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(t43.g);
        this.f.addListener(new bt8(this, (byte) 24));
        this.f.start();
        this.r.R0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - pm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = pm.M(14.0f) + size;
        ti8 ti8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ti8Var.getLayoutParams();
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
        ti8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
