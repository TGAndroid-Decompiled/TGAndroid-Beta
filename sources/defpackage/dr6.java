package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class dr6 extends cg0 {
    public final ule K;
    public final fr6 L;

    public dr6(fr6 fr6Var, Context context, ule uleVar) {
        super(context);
        this.L = fr6Var;
        this.K = uleVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        fr6 fr6Var = this.L;
        jgb jgbVar = fr6Var.R;
        if (fr6Var.r != null) {
            float M2 = nm.M(1.0f);
            jgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jgbVar.a = false;
            jgbVar.b = false;
            jgbVar.v = true;
            jgbVar.o = false;
            jgbVar.J = this.K;
            TL_stories.StoryItem storyItem = fr6Var.r;
            jgbVar.d = storyItem;
            mgb.h(storyItem.dialogId, canvas, this.a, jgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
