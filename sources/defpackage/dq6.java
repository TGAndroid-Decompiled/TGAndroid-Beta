package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class dq6 extends mf0 {
    public final ayb H;
    public final fq6 I;

    public dq6(fq6 fq6Var, Context context, ayb aybVar) {
        super(context);
        this.I = fq6Var;
        this.H = aybVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        fq6 fq6Var = this.I;
        pgb pgbVar = fq6Var.O;
        if (fq6Var.r != null) {
            float M2 = bm.M(1.0f);
            pgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            pgbVar.a = false;
            pgbVar.b = false;
            pgbVar.v = true;
            pgbVar.o = false;
            pgbVar.J = this.H;
            TL_stories.StoryItem storyItem = fq6Var.r;
            pgbVar.d = storyItem;
            sgb.h(storyItem.dialogId, canvas, this.a, pgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
