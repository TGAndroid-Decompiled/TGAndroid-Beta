package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class u02 extends zr0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public u02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new gi9((byte) 3);
        ew ewVar = new ew((byte) 1, context, this);
        this.c = ewVar;
        ewVar.setOverScrollMode(2);
        ewVar.setClipToPadding(false);
        ewVar.setClipToOutline(true);
        ewVar.l(new x(this, (byte) 8));
        addView(ewVar);
        paint.setColor(l8c.v0(null, l8c.rj, false));
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.updateColors();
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
