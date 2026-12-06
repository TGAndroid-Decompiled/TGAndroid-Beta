package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class a25 extends ric {
    public final e03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public a25(Context context) {
        super(context, 0, 0, false);
        this.c0 = new e03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        e03 e03Var = this.c0;
        uc0 uc0Var = this.F;
        if (z) {
            uc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            e03Var.c = valueOf;
            e03Var.e = e03Var.b.measureText(valueOf);
            e03Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            uc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                uc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                uc0Var.h(-10703110, -12481584);
            } else {
                uc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(ro0.h() * prepaidGiveaway.quantity);
            e03Var.c = valueOf2;
            e03Var.e = e03Var.b.measureText(valueOf2);
            e03Var.invalidateSelf();
        }
        this.b.i(e03Var);
    }
}
