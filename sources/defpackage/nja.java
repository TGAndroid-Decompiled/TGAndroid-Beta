package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class nja extends FrameLayout {
    public final View a;
    public final ura b;
    public final ura c;
    public final yv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final zja r;

    public nja(zja zjaVar, Context context) {
        super(context);
        this.r = zjaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = pl.M(18.0f);
        int i = wtb.O5;
        int i2 = zja.P2;
        Drawable b0 = wtb.b0(M, wtb.v0(i, zjaVar.H0));
        qub M2 = uub.M(i);
        stb stbVar = zjaVar.H0;
        view.setBackground(b0);
        uub.j(view, b0, M2, null, stbVar);
        addView(view, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        yv8 yv8Var = new yv8((byte) 7, context, this);
        this.d = yv8Var;
        addView(yv8Var, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        int i3 = wtb.eh;
        uub.W(uraVar, i3, zjaVar.H0);
        uraVar.setTextSize(13);
        uraVar.setLeftDrawable(2131232404);
        uraVar.l(qf6.M0(2131743011, null), false);
        uraVar.setGravity(17);
        addView(uraVar, sye.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        uraVar.setOnClickListener(new View.OnClickListener(this) {
            public final nja b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                nja njaVar = this.b;
                switch (b) {
                    case 0:
                        njaVar.a(0);
                        return;
                    default:
                        njaVar.a(1);
                        return;
                }
            }
        });
        ura uraVar2 = new ura(context);
        this.b = uraVar2;
        uub.W(uraVar2, i3, zjaVar.H0);
        uraVar2.setTextSize(13);
        uraVar2.setLeftDrawable(2131232405);
        uraVar2.l(qf6.M0(2131743010, null), false);
        uraVar2.setGravity(17);
        addView(uraVar2, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        uraVar2.setOnClickListener(new View.OnClickListener(this) {
            public final nja b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                nja njaVar = this.b;
                switch (b) {
                    case 0:
                        njaVar.a(0);
                        return;
                    default:
                        njaVar.a(1);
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
        yv8 yv8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = yv8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(yv8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(k63.g);
        this.f.addListener(new rb9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - pl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = pl.M(14.0f) + size;
        yv8 yv8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yv8Var.getLayoutParams();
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
        yv8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
