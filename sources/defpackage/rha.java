package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class rha extends FrameLayout {
    public final View a;
    public final xpa b;
    public final xpa c;
    public final eu8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final dia r;

    public rha(dia diaVar, Context context) {
        super(context);
        this.r = diaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = hl.M(18.0f);
        int i = xrb.O5;
        int i2 = dia.T2;
        Drawable b0 = xrb.b0(M, xrb.v0(i, diaVar.J0));
        rsb M2 = vsb.M(i);
        trb trbVar = diaVar.J0;
        view.setBackground(b0);
        vsb.j(view, b0, M2, null, trbVar);
        addView(view, rwe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        eu8 eu8Var = new eu8((byte) 7, context, this);
        this.d = eu8Var;
        addView(eu8Var, rwe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        int i3 = xrb.eh;
        vsb.W(xpaVar, i3, diaVar.J0);
        xpaVar.setTextSize(13);
        xpaVar.setLeftDrawable(2131232404);
        xpaVar.l(xd6.M0(2131743019, null), false);
        xpaVar.setGravity(17);
        addView(xpaVar, rwe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        xpaVar.setOnClickListener(new View.OnClickListener(this) {
            public final rha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rha rhaVar = this.b;
                switch (b) {
                    case 0:
                        rhaVar.a(0);
                        return;
                    default:
                        rhaVar.a(1);
                        return;
                }
            }
        });
        xpa xpaVar2 = new xpa(context);
        this.b = xpaVar2;
        vsb.W(xpaVar2, i3, diaVar.J0);
        xpaVar2.setTextSize(13);
        xpaVar2.setLeftDrawable(2131232405);
        xpaVar2.l(xd6.M0(2131743018, null), false);
        xpaVar2.setGravity(17);
        addView(xpaVar2, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        xpaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final rha b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rha rhaVar = this.b;
                switch (b) {
                    case 0:
                        rhaVar.a(0);
                        return;
                    default:
                        rhaVar.a(1);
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
        eu8 eu8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = eu8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(eu8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(v43.g);
        this.f.addListener(new gs9(this, (byte) 11));
        this.f.start();
        this.r.W0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - hl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = hl.M(14.0f) + size;
        eu8 eu8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) eu8Var.getLayoutParams();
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
        eu8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
