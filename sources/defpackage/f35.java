package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class f35 extends kjc {
    public final j03 c0;
    public TL_stories.PrepaidGiveaway d0;

    public f35(Context context) {
        super(context, 0, 0, false);
        this.c0 = new j03(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        j03 j03Var = this.c0;
        zc0 zc0Var = this.F;
        if (z) {
            zc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            j03Var.c = valueOf;
            j03Var.e = j03Var.b.measureText(valueOf);
            j03Var.invalidateSelf();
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
            String valueOf2 = String.valueOf(wo0.h() * prepaidGiveaway.quantity);
            j03Var.c = valueOf2;
            j03Var.e = j03Var.b.measureText(valueOf2);
            j03Var.invalidateSelf();
        }
        this.b.i(j03Var);
    }
}
