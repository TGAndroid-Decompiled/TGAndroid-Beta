package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class u15 extends kic {
    public final zz2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public u15(Context context) {
        super(context, 0, 0, false);
        this.c0 = new zz2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        zz2 zz2Var = this.c0;
        pc0 pc0Var = this.F;
        if (z) {
            pc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            zz2Var.c = valueOf;
            zz2Var.e = zz2Var.b.measureText(valueOf);
            zz2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            pc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                pc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                pc0Var.h(-10703110, -12481584);
            } else {
                pc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(mo0.h() * prepaidGiveaway.quantity);
            zz2Var.c = valueOf2;
            zz2Var.e = zz2Var.b.measureText(valueOf2);
            zz2Var.invalidateSelf();
        }
        this.b.i(zz2Var);
    }
}
