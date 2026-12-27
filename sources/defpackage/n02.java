package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class n02 extends ur0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public n02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new ai9((byte) 3);
        cw cwVar = new cw((byte) 1, context, this);
        this.c = cwVar;
        cwVar.setOverScrollMode(2);
        cwVar.setClipToPadding(false);
        cwVar.setClipToOutline(true);
        cwVar.l(new x(this, (byte) 8));
        addView(cwVar);
        paint.setColor(ord.v0(null, ord.rj, false));
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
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
