package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class jl6 extends df0 {
    public final wqb H;
    public final ll6 I;

    public jl6(ll6 ll6Var, Context context, wqb wqbVar) {
        super(context);
        this.I = ll6Var;
        this.H = wqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int L;
        ll6 ll6Var = this.I;
        n9b n9bVar = ll6Var.O;
        if (ll6Var.r != null) {
            float L2 = hm.L(1.0f);
            n9bVar.F.set(L2, L2, getMeasuredWidth() - L, getMeasuredHeight() - L);
            n9bVar.a = false;
            n9bVar.b = false;
            n9bVar.v = true;
            n9bVar.o = false;
            n9bVar.J = this.H;
            TL_stories.StoryItem storyItem = ll6Var.r;
            n9bVar.d = storyItem;
            q9b.h(storyItem.dialogId, canvas, this.a, n9bVar);
            return;
        }
        super.onDraw(canvas);
    }
}
