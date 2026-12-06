package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class ela extends FrameLayout {
    public final View a;
    public final tta b;
    public final tta c;
    public final ox8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final qla r;

    public ela(qla qlaVar, Context context) {
        super(context);
        this.r = qlaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = ul.M(18.0f);
        int i = svb.O5;
        int i2 = qla.P2;
        Drawable b0 = svb.b0(M, svb.w0(i, qlaVar.H0));
        mwb M2 = qwb.M(i);
        nvb nvbVar = qlaVar.H0;
        view.setBackground(b0);
        qwb.j(view, b0, M2, null, nvbVar);
        addView(view, n0f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ox8 ox8Var = new ox8((byte) 8, context, this);
        this.d = ox8Var;
        addView(ox8Var, n0f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        int i3 = svb.ch;
        qwb.W(ttaVar, i3, qlaVar.H0);
        ttaVar.setTextSize(13);
        ttaVar.setLeftDrawable(2131232404);
        ttaVar.l(fg6.M0(2131742969, null), false);
        ttaVar.setGravity(17);
        addView(ttaVar, n0f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        ttaVar.setOnClickListener(new View.OnClickListener(this) {
            public final ela b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ela elaVar = this.b;
                switch (b) {
                    case 0:
                        elaVar.a(0);
                        return;
                    default:
                        elaVar.a(1);
                        return;
                }
            }
        });
        tta ttaVar2 = new tta(context);
        this.b = ttaVar2;
        qwb.W(ttaVar2, i3, qlaVar.H0);
        ttaVar2.setTextSize(13);
        ttaVar2.setLeftDrawable(2131232405);
        ttaVar2.l(fg6.M0(2131742968, null), false);
        ttaVar2.setGravity(17);
        addView(ttaVar2, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        ttaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final ela b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ela elaVar = this.b;
                switch (b) {
                    case 0:
                        elaVar.a(0);
                        return;
                    default:
                        elaVar.a(1);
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
        ox8 ox8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = ox8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ox8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(n63.g);
        this.f.addListener(new g59(this, (byte) 17));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - ul.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = ul.M(14.0f) + size;
        ox8 ox8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ox8Var.getLayoutParams();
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
        ox8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
