package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sx1 extends oq0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public sx1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new n59((byte) 3);
        pv pvVar = new pv((byte) 1, context, this);
        this.c = pvVar;
        pvVar.setOverScrollMode(2);
        pvVar.setClipToPadding(false);
        pvVar.setClipToOutline(true);
        pvVar.l(new x(this, (byte) 8));
        addView(pvVar);
        paint.setColor(ave.v0(null, ave.rj, false));
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.updateColors();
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
            this.w.C2();
        }
    }
}
