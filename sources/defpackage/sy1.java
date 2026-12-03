package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 extends xp0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public sy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new v59((byte) 3);
        ru ruVar = new ru((byte) 1, context, this);
        this.c = ruVar;
        ruVar.setOverScrollMode(2);
        ruVar.setClipToPadding(false);
        ruVar.setClipToOutline(true);
        ruVar.j(new y(this, (byte) 7));
        addView(ruVar);
        paint.setColor(wtb.w0(null, wtb.zj, false));
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.updateColors();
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
