package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class fq6 extends mf0 {
    public final cyb H;
    public final hq6 I;

    public fq6(hq6 hq6Var, Context context, cyb cybVar) {
        super(context);
        this.I = hq6Var;
        this.H = cybVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        hq6 hq6Var = this.I;
        rgb rgbVar = hq6Var.O;
        if (hq6Var.r != null) {
            float M2 = bm.M(1.0f);
            rgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            rgbVar.a = false;
            rgbVar.b = false;
            rgbVar.v = true;
            rgbVar.o = false;
            rgbVar.J = this.H;
            TL_stories.StoryItem storyItem = hq6Var.r;
            rgbVar.d = storyItem;
            ugb.h(storyItem.dialogId, canvas, this.a, rgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
