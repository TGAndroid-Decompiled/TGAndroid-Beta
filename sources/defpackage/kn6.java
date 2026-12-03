package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class kn6 extends bf0 {
    public final stb H;
    public final mn6 I;

    public kn6(mn6 mn6Var, Context context, stb stbVar) {
        super(context);
        this.I = mn6Var;
        this.H = stbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        mn6 mn6Var = this.I;
        lcb lcbVar = mn6Var.O;
        if (mn6Var.r != null) {
            float M2 = pl.M(1.0f);
            lcbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            lcbVar.a = false;
            lcbVar.b = false;
            lcbVar.v = true;
            lcbVar.o = false;
            lcbVar.J = this.H;
            TL_stories.StoryItem storyItem = mn6Var.r;
            lcbVar.d = storyItem;
            ocb.h(storyItem.dialogId, canvas, this.a, lcbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
