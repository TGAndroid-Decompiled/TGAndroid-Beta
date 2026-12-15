package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class cq6 extends mf0 {
    public final yxb H;
    public final eq6 I;

    public cq6(eq6 eq6Var, Context context, yxb yxbVar) {
        super(context);
        this.I = eq6Var;
        this.H = yxbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        eq6 eq6Var = this.I;
        ogb ogbVar = eq6Var.O;
        if (eq6Var.r != null) {
            float M2 = bm.M(1.0f);
            ogbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            ogbVar.a = false;
            ogbVar.b = false;
            ogbVar.v = true;
            ogbVar.o = false;
            ogbVar.J = this.H;
            TL_stories.StoryItem storyItem = eq6Var.r;
            ogbVar.d = storyItem;
            rgb.h(storyItem.dialogId, canvas, this.a, ogbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
