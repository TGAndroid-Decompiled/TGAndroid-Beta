package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class boa extends FrameLayout {
    public final View a;
    public final bwa b;
    public final bwa c;
    public final vv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final noa r;

    public boa(noa noaVar, Context context) {
        super(context);
        this.r = noaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = nm.M(18.0f);
        int i = yle.I5;
        int i2 = noa.S2;
        Drawable Z = yle.Z(M, yle.u0(i, noaVar.K0));
        wme M2 = ane.M(i);
        ule uleVar = noaVar.K0;
        view.setBackground(Z);
        ane.j(view, Z, M2, null, uleVar);
        addView(view, euh.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        vv8 vv8Var = new vv8((byte) 9, context, this);
        this.d = vv8Var;
        addView(vv8Var, euh.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        int i3 = yle.Wg;
        ane.W(bwaVar, i3, noaVar.K0);
        bwaVar.setTextSize(13);
        bwaVar.setLeftDrawable(2131232411);
        bwaVar.l(fj6.M0(2131742785, null), false);
        bwaVar.setGravity(17);
        addView(bwaVar, euh.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        bwaVar.setOnClickListener(new View.OnClickListener(this) {
            public final boa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                boa boaVar = this.b;
                switch (b) {
                    case 0:
                        boaVar.a(0);
                        return;
                    default:
                        boaVar.a(1);
                        return;
                }
            }
        });
        bwa bwaVar2 = new bwa(context);
        this.b = bwaVar2;
        ane.W(bwaVar2, i3, noaVar.K0);
        bwaVar2.setTextSize(13);
        bwaVar2.setLeftDrawable(2131232412);
        bwaVar2.l(fj6.M0(2131742784, null), false);
        bwaVar2.setGravity(17);
        addView(bwaVar2, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        bwaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final boa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                boa boaVar = this.b;
                switch (b) {
                    case 0:
                        boaVar.a(0);
                        return;
                    default:
                        boaVar.a(1);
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
        vv8 vv8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = vv8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(vv8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(i63.g);
        this.f.addListener(new by8(this, (byte) 24));
        this.f.start();
        this.r.R0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - nm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = nm.M(14.0f) + size;
        vv8 vv8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vv8Var.getLayoutParams();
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
        vv8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
