package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class ao6 extends gf0 {
    public final nvb H;
    public final co6 I;

    public ao6(co6 co6Var, Context context, nvb nvbVar) {
        super(context);
        this.I = co6Var;
        this.H = nvbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        co6 co6Var = this.I;
        jeb jebVar = co6Var.O;
        if (co6Var.r != null) {
            float M2 = ul.M(1.0f);
            jebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jebVar.a = false;
            jebVar.b = false;
            jebVar.v = true;
            jebVar.o = false;
            jebVar.J = this.H;
            TL_stories.StoryItem storyItem = co6Var.r;
            jebVar.d = storyItem;
            meb.h(storyItem.dialogId, canvas, this.a, jebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
