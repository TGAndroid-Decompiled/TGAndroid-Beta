package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class in6 extends af0 {
    public final rtb H;
    public final kn6 I;

    public in6(kn6 kn6Var, Context context, rtb rtbVar) {
        super(context);
        this.I = kn6Var;
        this.H = rtbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        kn6 kn6Var = this.I;
        jcb jcbVar = kn6Var.O;
        if (kn6Var.r != null) {
            float M2 = ol.M(1.0f);
            jcbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jcbVar.a = false;
            jcbVar.b = false;
            jcbVar.v = true;
            jcbVar.o = false;
            jcbVar.J = this.H;
            TL_stories.StoryItem storyItem = kn6Var.r;
            jcbVar.d = storyItem;
            mcb.h(storyItem.dialogId, canvas, this.a, jcbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
