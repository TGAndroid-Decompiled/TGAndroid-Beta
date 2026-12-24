package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class vq6 extends mf0 {
    public final k0c H;
    public final xq6 I;

    public vq6(xq6 xq6Var, Context context, k0c k0cVar) {
        super(context);
        this.I = xq6Var;
        this.H = k0cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        xq6 xq6Var = this.I;
        lib libVar = xq6Var.O;
        if (xq6Var.r != null) {
            float M2 = bm.M(1.0f);
            libVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            libVar.a = false;
            libVar.b = false;
            libVar.v = true;
            libVar.o = false;
            libVar.J = this.H;
            TL_stories.StoryItem storyItem = xq6Var.r;
            libVar.d = storyItem;
            oib.h(storyItem.dialogId, canvas, this.a, libVar);
            return;
        }
        super.onDraw(canvas);
    }
}
