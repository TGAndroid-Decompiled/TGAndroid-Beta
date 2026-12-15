package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class jna extends FrameLayout {
    public final View a;
    public final yva b;
    public final yva c;
    public final sz8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final wna r;

    public jna(wna wnaVar, Context context) {
        super(context);
        this.r = wnaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = gyb.I5;
        int i2 = wna.P2;
        Drawable Y = gyb.Y(M, gyb.u0(i, wnaVar.H0));
        ezb M2 = izb.M(i);
        cyb cybVar = wnaVar.H0;
        view.setBackground(Y);
        izb.j(view, Y, M2, null, cybVar);
        addView(view, l3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        sz8 sz8Var = new sz8((byte) 8, context, this);
        this.d = sz8Var;
        addView(sz8Var, l3f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        int i3 = gyb.Wg;
        izb.W(yvaVar, i3, wnaVar.H0);
        yvaVar.setTextSize(13);
        yvaVar.setLeftDrawable(2131232406);
        yvaVar.l(ki6.M0(2131742929, null), false);
        yvaVar.setGravity(17);
        addView(yvaVar, l3f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        yvaVar.setOnClickListener(new View.OnClickListener(this) {
            public final jna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jna jnaVar = this.b;
                switch (b) {
                    case 0:
                        jnaVar.a(0);
                        return;
                    default:
                        jnaVar.a(1);
                        return;
                }
            }
        });
        yva yvaVar2 = new yva(context);
        this.b = yvaVar2;
        izb.W(yvaVar2, i3, wnaVar.H0);
        yvaVar2.setTextSize(13);
        yvaVar2.setLeftDrawable(2131232407);
        yvaVar2.l(ki6.M0(2131742928, null), false);
        yvaVar2.setGravity(17);
        addView(yvaVar2, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        yvaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final jna b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jna jnaVar = this.b;
                switch (b) {
                    case 0:
                        jnaVar.a(0);
                        return;
                    default:
                        jnaVar.a(1);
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
        sz8 sz8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = sz8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(sz8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(f73.g);
        this.f.addListener(new c19(this, (byte) 20));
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
        sz8 sz8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sz8Var.getLayoutParams();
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
        sz8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
