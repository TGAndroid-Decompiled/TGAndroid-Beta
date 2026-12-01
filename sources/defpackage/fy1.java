package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fy1 extends lp0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public fy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new c59((byte) 3);
        eu euVar = new eu((byte) 1, context, this);
        this.c = euVar;
        euVar.setOverScrollMode(2);
        euVar.setClipToPadding(false);
        euVar.setClipToOutline(true);
        euVar.j(new y(this, (byte) 7));
        addView(euVar);
        paint.setColor(ctb.w0(null, ctb.zj, false));
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.updateColors();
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
            this.w.u2();
        }
    }
}
