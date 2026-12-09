package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class ama extends FrameLayout {
    public final View a;
    public final qua b;
    public final qua c;
    public final uy8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final nma r;

    public ama(nma nmaVar, Context context) {
        super(context);
        this.r = nmaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = bm.M(18.0f);
        int i = nwb.O5;
        int i2 = nma.P2;
        Drawable b0 = nwb.b0(M, nwb.w0(i, nmaVar.H0));
        hxb M2 = lxb.M(i);
        iwb iwbVar = nmaVar.H0;
        view.setBackground(b0);
        lxb.j(view, b0, M2, null, iwbVar);
        addView(view, k1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        uy8 uy8Var = new uy8((byte) 8, context, this);
        this.d = uy8Var;
        addView(uy8Var, k1f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        int i3 = nwb.ch;
        lxb.W(quaVar, i3, nmaVar.H0);
        quaVar.setTextSize(13);
        quaVar.setLeftDrawable(2131232406);
        quaVar.l(kh6.M0(2131742960, null), false);
        quaVar.setGravity(17);
        addView(quaVar, k1f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        quaVar.setOnClickListener(new View.OnClickListener(this) {
            public final ama b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ama amaVar = this.b;
                switch (b) {
                    case 0:
                        amaVar.a(0);
                        return;
                    default:
                        amaVar.a(1);
                        return;
                }
            }
        });
        qua quaVar2 = new qua(context);
        this.b = quaVar2;
        lxb.W(quaVar2, i3, nmaVar.H0);
        quaVar2.setTextSize(13);
        quaVar2.setLeftDrawable(2131232407);
        quaVar2.l(kh6.M0(2131742959, null), false);
        quaVar2.setGravity(17);
        addView(quaVar2, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        quaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final ama b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ama amaVar = this.b;
                switch (b) {
                    case 0:
                        amaVar.a(0);
                        return;
                    default:
                        amaVar.a(1);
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
        uy8 uy8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = uy8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(uy8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(t63.g);
        this.f.addListener(new h39(this, (byte) 19));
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
        uy8 uy8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uy8Var.getLayoutParams();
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
        uy8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
