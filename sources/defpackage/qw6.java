package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class qw6 extends vg0 {
    public final krd K;
    public final sw6 L;

    public qw6(sw6 sw6Var, Context context, krd krdVar) {
        super(context);
        this.L = sw6Var;
        this.K = krdVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        sw6 sw6Var = this.L;
        aqb aqbVar = sw6Var.R;
        if (sw6Var.r != null) {
            float M2 = an.M(1.0f);
            aqbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            aqbVar.a = false;
            aqbVar.b = false;
            aqbVar.v = true;
            aqbVar.o = false;
            aqbVar.J = this.K;
            TL_stories.StoryItem storyItem = sw6Var.r;
            aqbVar.d = storyItem;
            dqb.h(storyItem.dialogId, canvas, this.a, aqbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
