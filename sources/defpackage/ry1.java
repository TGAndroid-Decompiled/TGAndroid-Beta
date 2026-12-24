package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ry1 extends hq0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public ry1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new mb9((byte) 3);
        cv cvVar = new cv((byte) 1, context, this);
        this.c = cvVar;
        cvVar.setOverScrollMode(2);
        cvVar.setClipToPadding(false);
        cvVar.setClipToOutline(true);
        cvVar.l(new y(this, (byte) 7));
        addView(cvVar);
        paint.setColor(p0c.v0(null, p0c.rj, false));
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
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
            this.w.t2();
        }
    }
}
