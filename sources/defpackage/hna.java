package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class hna extends FrameLayout {
    public final View a;
    public final wva b;
    public final wva c;
    public final qz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final una r;

    public hna(una unaVar, Context context) {
        super(context);
        this.r = unaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = eyb.I5;
        int i2 = una.P2;
        Drawable Y = eyb.Y(M, eyb.u0(i, unaVar.H0));
        czb M2 = gzb.M(i);
        ayb aybVar = unaVar.H0;
        view.setBackground(Y);
        gzb.j(view, Y, M2, null, aybVar);
        addView(view, j3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        qz8 qz8Var = new qz8((byte) 8, context, this);
        this.d = qz8Var;
        addView(qz8Var, j3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        int i3 = eyb.Wg;
        gzb.W(wvaVar, i3, unaVar.H0);
        wvaVar.setTextSize(13);
        wvaVar.setLeftDrawable(2131232406);
        wvaVar.l(ii6.M0(2131742929, null), false);
        wvaVar.setGravity(17);
        addView(wvaVar, j3f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        wvaVar.setOnClickListener(new View.OnClickListener(this) {
            public final hna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hna hnaVar = this.b;
                switch (b) {
                    case 0:
                        hnaVar.a(0);
                        return;
                    default:
                        hnaVar.a(1);
                        return;
                }
            }
        });
        wva wvaVar2 = new wva(context);
        this.b = wvaVar2;
        gzb.W(wvaVar2, i3, unaVar.H0);
        wvaVar2.setTextSize(13);
        wvaVar2.setLeftDrawable(2131232407);
        wvaVar2.l(ii6.M0(2131742928, null), false);
        wvaVar2.setGravity(17);
        addView(wvaVar2, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        wvaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final hna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hna hnaVar = this.b;
                switch (b) {
                    case 0:
                        hnaVar.a(0);
                        return;
                    default:
                        hnaVar.a(1);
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
        qz8 qz8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = qz8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(qz8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new a19(this, (byte) 20));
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
        qz8 qz8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) qz8Var.getLayoutParams();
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
        qz8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
