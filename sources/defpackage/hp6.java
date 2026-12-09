package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class hp6 extends lf0 {
    public final iwb H;
    public final jp6 I;

    public hp6(jp6 jp6Var, Context context, iwb iwbVar) {
        super(context);
        this.I = jp6Var;
        this.H = iwbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        jp6 jp6Var = this.I;
        efb efbVar = jp6Var.O;
        if (jp6Var.r != null) {
            float M2 = bm.M(1.0f);
            efbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            efbVar.a = false;
            efbVar.b = false;
            efbVar.v = true;
            efbVar.o = false;
            efbVar.J = this.H;
            TL_stories.StoryItem storyItem = jp6Var.r;
            efbVar.d = storyItem;
            hfb.h(storyItem.dialogId, canvas, this.a, efbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
