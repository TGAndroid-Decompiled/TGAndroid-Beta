package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class pm6 extends ne0 {
    public final vsb H;
    public final rm6 I;

    public pm6(rm6 rm6Var, Context context, vsb vsbVar) {
        super(context);
        this.I = rm6Var;
        this.H = vsbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        rm6 rm6Var = this.I;
        obb obbVar = rm6Var.O;
        if (rm6Var.r != null) {
            float M2 = gl.M(1.0f);
            obbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            obbVar.a = false;
            obbVar.b = false;
            obbVar.v = true;
            obbVar.o = false;
            obbVar.J = this.H;
            TL_stories.StoryItem storyItem = rm6Var.r;
            obbVar.d = storyItem;
            rbb.h(storyItem.dialogId, canvas, this.a, obbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
