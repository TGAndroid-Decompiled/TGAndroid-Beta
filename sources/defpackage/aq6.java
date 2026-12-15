package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class aq6 extends mf0 {
    public final rxb H;
    public final cq6 I;

    public aq6(cq6 cq6Var, Context context, rxb rxbVar) {
        super(context);
        this.I = cq6Var;
        this.H = rxbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        cq6 cq6Var = this.I;
        lgb lgbVar = cq6Var.O;
        if (cq6Var.r != null) {
            float M2 = bm.M(1.0f);
            lgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            lgbVar.a = false;
            lgbVar.b = false;
            lgbVar.v = true;
            lgbVar.o = false;
            lgbVar.J = this.H;
            TL_stories.StoryItem storyItem = cq6Var.r;
            lgbVar.d = storyItem;
            ogb.h(storyItem.dialogId, canvas, this.a, lgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
