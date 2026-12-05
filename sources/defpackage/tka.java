package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public final class tka extends FrameLayout {
    public final View a;
    public final gta b;
    public final gta c;
    public final fx8 d;
    public boolean e;
    public AnimatorSet f;
    public final Paint h;
    public final RectF n;
    public final fla r;

    public tka(fla flaVar, Context context) {
        super(context);
        this.r = flaVar;
        this.h = new Paint(1);
        this.n = new RectF();
        View view = new View(context);
        this.a = view;
        int M = pl.M(18.0f);
        int i = lvb.O5;
        int i2 = fla.P2;
        Drawable b0 = lvb.b0(M, lvb.v0(i, flaVar.H0));
        fwb M2 = jwb.M(i);
        hvb hvbVar = flaVar.H0;
        view.setBackground(b0);
        jwb.j(view, b0, M2, null, hvbVar);
        addView(view, j0f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        fx8 fx8Var = new fx8((byte) 7, context, this);
        this.d = fx8Var;
        addView(fx8Var, j0f.d(-1, 36.0f, 51, 14.0f, 0.0f, 14.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        int i3 = lvb.eh;
        jwb.W(gtaVar, i3, flaVar.H0);
        gtaVar.setTextSize(13);
        gtaVar.setLeftDrawable(2131232404);
        gtaVar.l(ag6.M0(2131742968, null), false);
        gtaVar.setGravity(17);
        addView(gtaVar, j0f.d(-1, -1.0f, 51, 14.0f, 0.0f, 0.0f, 0.0f));
        gtaVar.setOnClickListener(new View.OnClickListener(this) {
            public final tka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tka tkaVar = this.b;
                switch (b) {
                    case 0:
                        tkaVar.a(0);
                        return;
                    default:
                        tkaVar.a(1);
                        return;
                }
            }
        });
        gta gtaVar2 = new gta(context);
        this.b = gtaVar2;
        jwb.W(gtaVar2, i3, flaVar.H0);
        gtaVar2.setTextSize(13);
        gtaVar2.setLeftDrawable(2131232405);
        gtaVar2.l(ag6.M0(2131742967, null), false);
        gtaVar2.setGravity(17);
        addView(gtaVar2, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 14.0f, 0.0f));
        gtaVar2.setOnClickListener(new View.OnClickListener(this) {
            public final tka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tka tkaVar = this.b;
                switch (b) {
                    case 0:
                        tkaVar.a(0);
                        return;
                    default:
                        tkaVar.a(1);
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
        fx8 fx8Var = this.d;
        if (!z) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = fx8Var.getMeasuredWidth();
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(fx8Var, View.TRANSLATION_X, measuredWidth));
        this.f.setDuration(180L);
        this.f.setInterpolator(j63.g);
        this.f.addListener(new x49(this, (byte) 17));
        this.f.start();
        this.r.Q0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i) - pl.M(28.0f)) / 2;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).width = size;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = size;
        layoutParams.leftMargin = pl.M(14.0f) + size;
        fx8 fx8Var = this.d;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fx8Var.getLayoutParams();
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
        fx8Var.setTranslationX(f);
        super.onMeasure(i, i2);
    }
}
