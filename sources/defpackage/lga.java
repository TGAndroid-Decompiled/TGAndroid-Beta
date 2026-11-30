package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class lga extends FrameLayout {
    public final View a;
    public final qoa b;
    public final qoa c;
    public final vs8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final xga r;

    public lga(xga xgaVar, Context context) {
        super(context);
        this.r = xgaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = pqb.O5;
        int i2 = xga.T2;
        Drawable b0 = pqb.b0(M, pqb.v0(i, xgaVar.J0));
        jrb M2 = nrb.M(i);
        kqb kqbVar = xgaVar.J0;
        view.setBackground(b0);
        nrb.j(view, b0, M2, null, kqbVar);
        addView(view, que.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        vs8 vs8Var = new vs8((byte) 7, context, this);
        this.d = vs8Var;
        addView(vs8Var, que.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        int i3 = pqb.eh;
        nrb.W(qoaVar, i3, xgaVar.J0);
        qoaVar.setTextSize(13);
        qoaVar.setLeftDrawable(2131232404);
        qoaVar.l(sc6.M0(2131743019, null), false);
        qoaVar.setGravity(17);
        addView(qoaVar, que.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        qoaVar.setOnClickListener(new View.OnClickListener(this) {
            public final lga b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                lga lgaVar = this.b;
                switch (b) {
                    case 0:
                        lgaVar.a(0);
                        return;
                    default:
                        lgaVar.a(1);
                        return;
                }
            }
        });
        qoa qoaVar2 = new qoa(context);
        this.b = qoaVar2;
        nrb.W(qoaVar2, i3, xgaVar.J0);
        qoaVar2.setTextSize(13);
        qoaVar2.setLeftDrawable(2131232405);
        qoaVar2.l(sc6.M0(2131743018, null), false);
        qoaVar2.setGravity(17);
        addView(qoaVar2, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        qoaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final lga b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                lga lgaVar = this.b;
                switch (b) {
                    case 0:
                        lgaVar.a(0);
                        return;
                    default:
                        lgaVar.a(1);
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
        vs8 vs8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = vs8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(vs8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(t43.g);
        this.f.addListener(new zq9(this, (byte) 11));
        this.f.start();
        this.r.W0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - gl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = gl.M(14.0f) + size;
        vs8 vs8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vs8Var.getLayoutParams();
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
        vs8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
