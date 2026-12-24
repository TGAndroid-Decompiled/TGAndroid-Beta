package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class h95 extends ewc {
    public final a33 f0;
    public TL_stories.PrepaidGiveaway g0;

    public h95(Context context) {
        super(context, 0, 0, false);
        this.f0 = new a33(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        a33 a33Var = this.f0;
        le0 le0Var = this.I;
        if (z) {
            le0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            a33Var.c = valueOf;
            a33Var.e = a33Var.b.measureText(valueOf);
            a33Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            le0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                le0Var.h(-31392, -2796986);
            } else if (i == 6) {
                le0Var.h(-10703110, -12481584);
            } else {
                le0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(nq0.h() * prepaidGiveaway.quantity);
            a33Var.c = valueOf2;
            a33Var.e = a33Var.b.measureText(valueOf2);
            a33Var.invalidateSelf();
        }
        this.b.i(a33Var);
    }
}
