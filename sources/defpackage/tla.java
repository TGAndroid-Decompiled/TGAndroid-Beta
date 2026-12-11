package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class tla extends FrameLayout {
    public final View a;
    public final kua b;
    public final kua c;
    public final ly8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final gma r;

    public tla(gma gmaVar, Context context) {
        super(context);
        this.r = gmaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = am.M(18.0f);
        int i = jwb.O5;
        int i2 = gma.P2;
        Drawable b0 = jwb.b0(M, jwb.w0(i, gmaVar.H0));
        dxb M2 = hxb.M(i);
        ewb ewbVar = gmaVar.H0;
        view.setBackground(b0);
        hxb.j(view, b0, M2, null, ewbVar);
        addView(view, b1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ly8 ly8Var = new ly8((byte) 8, context, this);
        this.d = ly8Var;
        addView(ly8Var, b1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        int i3 = jwb.ch;
        hxb.W(kuaVar, i3, gmaVar.H0);
        kuaVar.setTextSize(13);
        kuaVar.setLeftDrawable(2131232406);
        kuaVar.l(jh6.M0(2131742946, null), false);
        kuaVar.setGravity(17);
        addView(kuaVar, b1f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        kuaVar.setOnClickListener(new View.OnClickListener(this) {
            public final tla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tla tlaVar = this.b;
                switch (b) {
                    case 0:
                        tlaVar.a(0);
                        return;
                    default:
                        tlaVar.a(1);
                        return;
                }
            }
        });
        kua kuaVar2 = new kua(context);
        this.b = kuaVar2;
        hxb.W(kuaVar2, i3, gmaVar.H0);
        kuaVar2.setTextSize(13);
        kuaVar2.setLeftDrawable(2131232407);
        kuaVar2.l(jh6.M0(2131742945, null), false);
        kuaVar2.setGravity(17);
        addView(kuaVar2, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        kuaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final tla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tla tlaVar = this.b;
                switch (b) {
                    case 0:
                        tlaVar.a(0);
                        return;
                    default:
                        tlaVar.a(1);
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
        ly8 ly8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = ly8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ly8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(r63.g);
        this.f.addListener(new w29(this, (byte) 19));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - am.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = am.M(14.0f) + size;
        ly8 ly8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ly8Var.getLayoutParams();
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
        ly8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
