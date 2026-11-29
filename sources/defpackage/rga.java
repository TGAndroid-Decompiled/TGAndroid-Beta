package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class rga extends FrameLayout {
    public final View a;
    public final yoa b;
    public final yoa c;
    public final fi9 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final dha r;

    public rga(dha dhaVar, Context context) {
        super(context);
        this.r = dhaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int L = hm.L(18.0f);
        int i = brb.O5;
        int i2 = dha.T2;
        Drawable b0 = brb.b0(L, brb.v0(i, dhaVar.J0));
        wrb M = asb.M(i);
        wqb wqbVar = dhaVar.J0;
        view.setBackground(b0);
        asb.j(view, b0, M, null, wqbVar);
        addView(view, dve.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        fi9 fi9Var = new fi9((byte) 6, context, this);
        this.d = fi9Var;
        addView(fi9Var, dve.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        int i3 = brb.eh;
        asb.W(yoaVar, i3, dhaVar.J0);
        yoaVar.setTextSize(13);
        yoaVar.setLeftDrawable(2131232402);
        yoaVar.l(nd6.M0(2131742995, null), false);
        yoaVar.setGravity(17);
        addView(yoaVar, dve.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        yoaVar.setOnClickListener(new View.OnClickListener(this) {
            public final rga b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rga rgaVar = this.b;
                switch (b) {
                    case 0:
                        rgaVar.a(0);
                        return;
                    default:
                        rgaVar.a(1);
                        return;
                }
            }
        });
        yoa yoaVar2 = new yoa(context);
        this.b = yoaVar2;
        asb.W(yoaVar2, i3, dhaVar.J0);
        yoaVar2.setTextSize(13);
        yoaVar2.setLeftDrawable(2131232403);
        yoaVar2.l(nd6.M0(2131742994, null), false);
        yoaVar2.setGravity(17);
        addView(yoaVar2, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        yoaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final rga b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rga rgaVar = this.b;
                switch (b) {
                    case 0:
                        rgaVar.a(0);
                        return;
                    default:
                        rgaVar.a(1);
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
        fi9 fi9Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = fi9Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(fi9Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(r53.g);
        this.f.addListener(new z89(this, (byte) 13));
        this.f.start();
        this.r.W0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - hm.L(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = hm.L(14.0f) + size;
        fi9 fi9Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fi9Var.getLayoutParams();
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
        fi9Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
