package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class mv6 extends xf0 {
    public final f6c K;
    public final ov6 L;

    public mv6(ov6 ov6Var, Context context, f6c f6cVar) {
        super(context);
        this.L = ov6Var;
        this.K = f6cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        ov6 ov6Var = this.L;
        job jobVar = ov6Var.R;
        if (ov6Var.r != null) {
            float M2 = cm.M(1.0f);
            jobVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            jobVar.a = false;
            jobVar.b = false;
            jobVar.v = true;
            jobVar.o = false;
            jobVar.J = this.K;
            TL_stories.StoryItem storyItem = ov6Var.r;
            jobVar.d = storyItem;
            mob.h(storyItem.dialogId, canvas, this.a, jobVar);
            return;
        }
        super.onDraw(canvas);
    }
}
