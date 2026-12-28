package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 extends wq0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public sy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new b99((byte) 3);
        ov ovVar = new ov((byte) 1, context, this);
        this.c = ovVar;
        ovVar.setOverScrollMode(2);
        ovVar.setClipToPadding(false);
        ovVar.setClipToOutline(true);
        ovVar.l(new x(this, (byte) 8));
        addView(ovVar);
        paint.setColor(aje.v0(null, aje.rj, false));
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        invalidate();
        setClipChildren(false);
        this.s = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.s) {
            this.s = true;
            float f = ChatActivityEnterView.s9;
            this.w.B2();
        }
    }
}
