package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class uw6 extends yg0 {
    public final z6c K;
    public final ww6 L;

    public uw6(ww6 ww6Var, Context context, z6c z6cVar) {
        super(context);
        this.L = ww6Var;
        this.K = z6cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        ww6 ww6Var = this.L;
        ipb ipbVar = ww6Var.R;
        if (ww6Var.r != null) {
            float M2 = cn.M(1.0f);
            ipbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            ipbVar.a = false;
            ipbVar.b = false;
            ipbVar.v = true;
            ipbVar.o = false;
            ipbVar.J = this.K;
            TL_stories.StoryItem storyItem = ww6Var.r;
            ipbVar.d = storyItem;
            lpb.h(storyItem.dialogId, canvas, this.a, ipbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
