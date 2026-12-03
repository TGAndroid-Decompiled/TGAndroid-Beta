package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class m15 extends vgc {
    public final a03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public m15(Context context) {
        super(context, 0, 0, false);
        this.c0 = new a03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (qf6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        a03 a03Var = this.c0;
        pc0 pc0Var = this.F;
        if (z) {
            pc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            a03Var.c = valueOf;
            a03Var.e = a03Var.b.measureText(valueOf);
            a03Var.invalidateSelf();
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
            a03Var.c = valueOf2;
            a03Var.e = a03Var.b.measureText(valueOf2);
            a03Var.invalidateSelf();
        }
        this.b.i(a03Var);
    }
}
