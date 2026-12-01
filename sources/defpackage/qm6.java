package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class qm6 extends ne0 {
    public final ysb H;
    public final sm6 I;

    public qm6(sm6 sm6Var, Context context, ysb ysbVar) {
        super(context);
        this.I = sm6Var;
        this.H = ysbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        sm6 sm6Var = this.I;
        qbb qbbVar = sm6Var.O;
        if (sm6Var.r != null) {
            float M2 = gl.M(1.0f);
            qbbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            qbbVar.a = false;
            qbbVar.b = false;
            qbbVar.v = true;
            qbbVar.o = false;
            qbbVar.J = this.H;
            TL_stories.StoryItem storyItem = sm6Var.r;
            qbbVar.d = storyItem;
            tbb.h(storyItem.dialogId, canvas, this.a, qbbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
