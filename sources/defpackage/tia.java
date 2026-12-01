package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class tia extends FrameLayout {
    public final View a;
    public final ara b;
    public final ara c;
    public final ev8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final fja r;

    public tia(fja fjaVar, Context context) {
        super(context);
        this.r = fjaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = gl.M(18.0f);
        int i = zsb.O5;
        int i2 = fja.P2;
        Drawable b0 = zsb.b0(M, zsb.v0(i, fjaVar.H0));
        ttb M2 = xtb.M(i);
        vsb vsbVar = fjaVar.H0;
        view.setBackground(b0);
        xtb.j(view, b0, M2, null, vsbVar);
        addView(view, rxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ev8 ev8Var = new ev8((byte) 7, context, this);
        this.d = ev8Var;
        addView(ev8Var, rxe.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        ara araVar = new ara(context);
        this.c = araVar;
        int i3 = zsb.eh;
        xtb.W(araVar, i3, fjaVar.H0);
        araVar.setTextSize(13);
        araVar.setLeftDrawable(2131232404);
        araVar.l(ue6.M0(2131743019, null), false);
        araVar.setGravity(17);
        addView(araVar, rxe.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        araVar.setOnClickListener(new View.OnClickListener(this) {
            public final tia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tia tiaVar = this.b;
                switch (b) {
                    case 0:
                        tiaVar.a(0);
                        return;
                    default:
                        tiaVar.a(1);
                        return;
                }
            }
        });
        ara araVar2 = new ara(context);
        this.b = araVar2;
        xtb.W(araVar2, i3, fjaVar.H0);
        araVar2.setTextSize(13);
        araVar2.setLeftDrawable(2131232405);
        araVar2.l(ue6.M0(2131743018, null), false);
        araVar2.setGravity(17);
        addView(araVar2, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        araVar2.setOnClickListener(new View.OnClickListener(this) {
            public final tia b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tia tiaVar = this.b;
                switch (b) {
                    case 0:
                        tiaVar.a(0);
                        return;
                    default:
                        tiaVar.a(1);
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
        ev8 ev8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = ev8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ev8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(q53.g);
        this.f.addListener(new va9(this, (byte) 13));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - gl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = gl.M(14.0f) + size;
        ev8 ev8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ev8Var.getLayoutParams();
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
        ev8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
