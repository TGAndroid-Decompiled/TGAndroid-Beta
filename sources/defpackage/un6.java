package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class un6 extends bf0 {
    public final hvb H;
    public final wn6 I;

    public un6(wn6 wn6Var, Context context, hvb hvbVar) {
        super(context);
        this.I = wn6Var;
        this.H = hvbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        wn6 wn6Var = this.I;
        aeb aebVar = wn6Var.O;
        if (wn6Var.r != null) {
            float M2 = pl.M(1.0f);
            aebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            aebVar.a = false;
            aebVar.b = false;
            aebVar.v = true;
            aebVar.o = false;
            aebVar.J = this.H;
            TL_stories.StoryItem storyItem = wn6Var.r;
            aebVar.d = storyItem;
            deb.h(storyItem.dialogId, canvas, this.a, aebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
