package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class dna extends FrameLayout {
    public final View a;
    public final sva b;
    public final sva c;
    public final lz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final qna r;

    public dna(qna qnaVar, Context context) {
        super(context);
        this.r = qnaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = vxb.I5;
        int i2 = qna.P2;
        Drawable Y = vxb.Y(M, vxb.u0(i, qnaVar.H0));
        tyb M2 = xyb.M(i);
        rxb rxbVar = qnaVar.H0;
        view.setBackground(Y);
        xyb.j(view, Y, M2, null, rxbVar);
        addView(view, x2f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        lz8 lz8Var = new lz8((byte) 8, context, this);
        this.d = lz8Var;
        addView(lz8Var, x2f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        sva svaVar = new sva(context);
        this.c = svaVar;
        int i3 = vxb.Wg;
        xyb.W(svaVar, i3, qnaVar.H0);
        svaVar.setTextSize(13);
        svaVar.setLeftDrawable(2131232406);
        svaVar.l(fi6.M0(2131742929, null), false);
        svaVar.setGravity(17);
        addView(svaVar, x2f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        svaVar.setOnClickListener(new View.OnClickListener(this) {
            public final dna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dna dnaVar = this.b;
                switch (b) {
                    case 0:
                        dnaVar.a(0);
                        return;
                    default:
                        dnaVar.a(1);
                        return;
                }
            }
        });
        sva svaVar2 = new sva(context);
        this.b = svaVar2;
        xyb.W(svaVar2, i3, qnaVar.H0);
        svaVar2.setTextSize(13);
        svaVar2.setLeftDrawable(2131232407);
        svaVar2.l(fi6.M0(2131742928, null), false);
        svaVar2.setGravity(17);
        addView(svaVar2, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        svaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final dna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dna dnaVar = this.b;
                switch (b) {
                    case 0:
                        dnaVar.a(0);
                        return;
                    default:
                        dnaVar.a(1);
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
        lz8 lz8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = lz8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(lz8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new w09(this, (byte) 20));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - bm.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = bm.M(14.0f) + size;
        lz8 lz8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz8Var.getLayoutParams();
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
        lz8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
