package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class pm6 extends ne0 {
    public final atb H;
    public final rm6 I;

    public pm6(rm6 rm6Var, Context context, atb atbVar) {
        super(context);
        this.I = rm6Var;
        this.H = atbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        rm6 rm6Var = this.I;
        sbb sbbVar = rm6Var.O;
        if (rm6Var.r != null) {
            float M2 = gl.M(1.0f);
            sbbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            sbbVar.a = false;
            sbbVar.b = false;
            sbbVar.v = true;
            sbbVar.o = false;
            sbbVar.J = this.H;
            TL_stories.StoryItem storyItem = rm6Var.r;
            sbbVar.d = storyItem;
            vbb.h(storyItem.dialogId, canvas, this.a, sbbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
