package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class f35 extends ajc {
    public final g03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public f35(Context context) {
        super(context, 0, 0, false);
        this.c0 = new g03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        g03 g03Var = this.c0;
        zc0 zc0Var = this.F;
        if (z) {
            zc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            g03Var.c = valueOf;
            g03Var.e = g03Var.b.measureText(valueOf);
            g03Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            zc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                zc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                zc0Var.h(-10703110, -12481584);
            } else {
                zc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(xo0.h() * prepaidGiveaway.quantity);
            g03Var.c = valueOf2;
            g03Var.e = g03Var.b.measureText(valueOf2);
            g03Var.invalidateSelf();
        }
        this.b.i(g03Var);
    }
}
