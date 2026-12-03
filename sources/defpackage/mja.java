package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class mja extends FrameLayout {
    public final View a;
    public final tra b;
    public final tra c;
    public final xv8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final yja r;

    public mja(yja yjaVar, Context context) {
        super(context);
        this.r = yjaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = ol.M(18.0f);
        int i = wtb.O5;
        int i2 = yja.P2;
        Drawable b0 = wtb.b0(M, wtb.v0(i, yjaVar.H0));
        qub M2 = uub.M(i);
        rtb rtbVar = yjaVar.H0;
        view.setBackground(b0);
        uub.j(view, b0, M2, null, rtbVar);
        addView(view, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        xv8 xv8Var = new xv8((byte) 7, context, this);
        this.d = xv8Var;
        addView(xv8Var, sye.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        int i3 = wtb.eh;
        uub.W(traVar, i3, yjaVar.H0);
        traVar.setTextSize(13);
        traVar.setLeftDrawable(2131232404);
        traVar.l(of6.M0(2131743013, null), false);
        traVar.setGravity(17);
        addView(traVar, sye.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        traVar.setOnClickListener(new View.OnClickListener(this) {
            public final mja b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                mja mjaVar = this.b;
                switch (b) {
                    case 0:
                        mjaVar.a(0);
                        return;
                    default:
                        mjaVar.a(1);
                        return;
                }
            }
        });
        tra traVar2 = new tra(context);
        this.b = traVar2;
        uub.W(traVar2, i3, yjaVar.H0);
        traVar2.setTextSize(13);
        traVar2.setLeftDrawable(2131232405);
        traVar2.l(of6.M0(2131743012, null), false);
        traVar2.setGravity(17);
        addView(traVar2, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        traVar2.setOnClickListener(new View.OnClickListener(this) {
            public final mja b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                mja mjaVar = this.b;
                switch (b) {
                    case 0:
                        mjaVar.a(0);
                        return;
                    default:
                        mjaVar.a(1);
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
        xv8 xv8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = xv8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(xv8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(j63.g);
        this.f.addListener(new qb9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - ol.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = ol.M(14.0f) + size;
        xv8 xv8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xv8Var.getLayoutParams();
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
        xv8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
