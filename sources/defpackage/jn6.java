package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class jn6 extends af0 {
    public final stb H;
    public final ln6 I;

    public jn6(ln6 ln6Var, Context context, stb stbVar) {
        super(context);
        this.I = ln6Var;
        this.H = stbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        ln6 ln6Var = this.I;
        kcb kcbVar = ln6Var.O;
        if (ln6Var.r != null) {
            float M2 = ol.M(1.0f);
            kcbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            kcbVar.a = false;
            kcbVar.b = false;
            kcbVar.v = true;
            kcbVar.o = false;
            kcbVar.J = this.H;
            TL_stories.StoryItem storyItem = ln6Var.r;
            kcbVar.d = storyItem;
            ncb.h(storyItem.dialogId, canvas, this.a, kcbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
