package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 extends yp0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public sy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new e79((byte) 3);
        su suVar = new su((byte) 1, context, this);
        this.c = suVar;
        suVar.setOverScrollMode(2);
        suVar.setClipToPadding(false);
        suVar.setClipToOutline(true);
        suVar.j(new y(this, (byte) 7));
        addView(suVar);
        paint.setColor(lvb.w0(null, lvb.zj, false));
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.updateColors();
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
            this.w.s2();
        }
    }
}
