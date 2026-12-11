package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class gp6 extends lf0 {
    public final ewb H;
    public final ip6 I;

    public gp6(ip6 ip6Var, Context context, ewb ewbVar) {
        super(context);
        this.I = ip6Var;
        this.H = ewbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        ip6 ip6Var = this.I;
        zeb zebVar = ip6Var.O;
        if (ip6Var.r != null) {
            float M2 = am.M(1.0f);
            zebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            zebVar.a = false;
            zebVar.b = false;
            zebVar.v = true;
            zebVar.o = false;
            zebVar.J = this.H;
            TL_stories.StoryItem storyItem = ip6Var.r;
            zebVar.d = storyItem;
            cfb.h(storyItem.dialogId, canvas, this.a, zebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
