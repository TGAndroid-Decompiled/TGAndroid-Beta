package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class q05 extends agc {
    public final gz2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public q05(Context context) {
        super(context, 0, 0, false);
        this.c0 = new gz2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, etb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        gz2 gz2Var = this.c0;
        bc0 bc0Var = this.F;
        if (z) {
            bc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            gz2Var.c = valueOf;
            gz2Var.e = gz2Var.b.measureText(valueOf);
            gz2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            bc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                bc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                bc0Var.h(-10703110, -12481584);
            } else {
                bc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(zn0.h() * prepaidGiveaway.quantity);
            gz2Var.c = valueOf2;
            gz2Var.e = gz2Var.b.measureText(valueOf2);
            gz2Var.invalidateSelf();
        }
        this.b.i(gz2Var);
    }
}
