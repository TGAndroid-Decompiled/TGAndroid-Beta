package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class ok6 extends de0 {
    public final kqb H;
    public final qk6 I;

    public ok6(qk6 qk6Var, Context context, kqb kqbVar) {
        super(context);
        this.I = qk6Var;
        this.H = kqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        qk6 qk6Var = this.I;
        f9b f9bVar = qk6Var.O;
        if (qk6Var.r != null) {
            float M2 = gl.M(1.0f);
            f9bVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            f9bVar.a = false;
            f9bVar.b = false;
            f9bVar.v = true;
            f9bVar.o = false;
            f9bVar.J = this.H;
            TL_stories.StoryItem storyItem = qk6Var.r;
            f9bVar.d = storyItem;
            i9b.h(storyItem.dialogId, canvas, this.a, f9bVar);
            return;
        }
        super.onDraw(canvas);
    }
}
