package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class u89 extends FrameLayout implements qrb {
    public final de0 a;
    public final kv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final rb0 e;

    public u89(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(getContext());
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(30.0f));
        kv kvVar = new kv(context);
        Paint paint2 = new Paint(1);
        kvVar.b = paint2;
        kvVar.c = kvVar.getContext().getDrawable(2131231939);
        int i = xrb.h5;
        paint2.setColor(xrb.w0(null, i, false));
        this.b = kvVar;
        kvVar.setAlpha(0.0f);
        addView(de0Var, rwe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(kvVar, rwe.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(xrb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - hl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(xrb.w0(null, xrb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
