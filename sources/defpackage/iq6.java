package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class iq6 extends cg0 {
    public final wie K;
    public final kq6 L;

    public iq6(kq6 kq6Var, Context context, wie wieVar) {
        super(context);
        this.L = kq6Var;
        this.K = wieVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        kq6 kq6Var = this.L;
        qeb qebVar = kq6Var.R;
        if (kq6Var.r != null) {
            float M2 = nm.M(1.0f);
            qebVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            qebVar.a = false;
            qebVar.b = false;
            qebVar.v = true;
            qebVar.o = false;
            qebVar.J = this.K;
            TL_stories.StoryItem storyItem = kq6Var.r;
            qebVar.d = storyItem;
            teb.h(storyItem.dialogId, canvas, this.a, qebVar);
            return;
        }
        super.onDraw(canvas);
    }
}
