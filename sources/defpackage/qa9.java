package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class qa9 extends FrameLayout implements ptb {
    public final bf0 a;
    public final xv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final pc0 e;

    public qa9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(getContext());
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(30.0f));
        xv xvVar = new xv(context);
        Paint paint2 = new Paint(1);
        xvVar.b = paint2;
        xvVar.c = xvVar.getContext().getDrawable(2131231939);
        int i = wtb.h5;
        paint2.setColor(wtb.w0(null, i, false));
        this.b = xvVar;
        xvVar.setAlpha(0.0f);
        addView(bf0Var, sye.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(xvVar, sye.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(wtb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(wtb.w0(null, wtb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
