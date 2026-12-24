package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class f45 extends wnc {
    public final q03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public f45(Context context) {
        super(context, 0, 0, false);
        this.c0 = new q03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        q03 q03Var = this.c0;
        ad0 ad0Var = this.F;
        if (z) {
            ad0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            q03Var.c = valueOf;
            q03Var.e = q03Var.b.measureText(valueOf);
            q03Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ad0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                ad0Var.h(-31392, -2796986);
            } else if (i == 6) {
                ad0Var.h(-10703110, -12481584);
            } else {
                ad0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(vo0.h() * prepaidGiveaway.quantity);
            q03Var.c = valueOf2;
            q03Var.e = q03Var.b.measureText(valueOf2);
            q03Var.invalidateSelf();
        }
        this.b.i(q03Var);
    }
}
