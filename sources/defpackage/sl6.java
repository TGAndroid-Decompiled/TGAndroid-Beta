package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class sl6 extends de0 {
    public final trb H;
    public final ul6 I;

    public sl6(ul6 ul6Var, Context context, trb trbVar) {
        super(context);
        this.I = ul6Var;
        this.H = trbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        ul6 ul6Var = this.I;
        mab mabVar = ul6Var.O;
        if (ul6Var.r != null) {
            float M2 = hl.M(1.0f);
            mabVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            mabVar.a = false;
            mabVar.b = false;
            mabVar.v = true;
            mabVar.o = false;
            mabVar.J = this.H;
            TL_stories.StoryItem storyItem = ul6Var.r;
            mabVar.d = storyItem;
            pab.h(storyItem.dialogId, canvas, this.a, mabVar);
            return;
        }
        super.onDraw(canvas);
    }
}
