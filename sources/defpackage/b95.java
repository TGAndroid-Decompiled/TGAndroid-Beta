package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class b95 extends jfe {
    public final s23 f0;
    public TL_stories.PrepaidGiveaway g0;

    public b95(Context context) {
        super(context, 0, 0, false);
        this.f0 = new s23(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        s23 s23Var = this.f0;
        je0 je0Var = this.I;
        if (z) {
            je0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            s23Var.c = valueOf;
            s23Var.e = s23Var.b.measureText(valueOf);
            s23Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            je0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                je0Var.h(-31392, -2796986);
            } else if (i == 6) {
                je0Var.h(-10703110, -12481584);
            } else {
                je0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(jq0.h() * prepaidGiveaway.quantity);
            s23Var.c = valueOf2;
            s23Var.e = s23Var.b.measureText(valueOf2);
            s23Var.invalidateSelf();
        }
        this.b.i(s23Var);
    }
}
