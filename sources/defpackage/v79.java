package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class v79 extends FrameLayout implements tqb {
    public final df0 a;
    public final kw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final rc0 e;

    public v79(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(getContext());
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(30.0f));
        kw kwVar = new kw(context);
        Paint paint2 = new Paint(1);
        kwVar.b = paint2;
        kwVar.c = kwVar.getContext().getDrawable(2131231937);
        int i = brb.h5;
        paint2.setColor(brb.w0(null, i, false));
        this.b = kwVar;
        kwVar.setAlpha(0.0f);
        addView(df0Var, dve.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(kwVar, dve.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(brb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - hm.L(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(brb.w0(null, brb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
