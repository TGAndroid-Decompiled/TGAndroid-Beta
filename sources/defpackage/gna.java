package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class gna extends FrameLayout {
    public final View a;
    public final vva b;
    public final vva c;
    public final pz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final tna r;

    public gna(tna tnaVar, Context context) {
        super(context);
        this.r = tnaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = cyb.I5;
        int i2 = tna.P2;
        Drawable Y = cyb.Y(M, cyb.u0(i, tnaVar.H0));
        azb M2 = ezb.M(i);
        yxb yxbVar = tnaVar.H0;
        view.setBackground(Y);
        ezb.j(view, Y, M2, null, yxbVar);
        addView(view, h3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        pz8 pz8Var = new pz8((byte) 8, context, this);
        this.d = pz8Var;
        addView(pz8Var, h3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.c = vvaVar;
        int i3 = cyb.Wg;
        ezb.W(vvaVar, i3, tnaVar.H0);
        vvaVar.setTextSize(13);
        vvaVar.setLeftDrawable(2131232406);
        vvaVar.l(hi6.M0(2131742929, null), false);
        vvaVar.setGravity(17);
        addView(vvaVar, h3f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        vvaVar.setOnClickListener(new View.OnClickListener(this) {
            public final gna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                gna gnaVar = this.b;
                switch (b) {
                    case 0:
                        gnaVar.a(0);
                        return;
                    default:
                        gnaVar.a(1);
                        return;
                }
            }
        });
        vva vvaVar2 = new vva(context);
        this.b = vvaVar2;
        ezb.W(vvaVar2, i3, tnaVar.H0);
        vvaVar2.setTextSize(13);
        vvaVar2.setLeftDrawable(2131232407);
        vvaVar2.l(hi6.M0(2131742928, null), false);
        vvaVar2.setGravity(17);
        addView(vvaVar2, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        vvaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final gna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                gna gnaVar = this.b;
                switch (b) {
                    case 0:
                        gnaVar.a(0);
                        return;
                    default:
                        gnaVar.a(1);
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
        pz8 pz8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = pz8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(pz8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new z09(this, (byte) 20));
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
        pz8 pz8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pz8Var.getLayoutParams();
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
        pz8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
