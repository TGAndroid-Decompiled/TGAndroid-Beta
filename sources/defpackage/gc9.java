package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class gc9 extends FrameLayout implements kvb {
    public final gf0 a;
    public final cw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final uc0 e;

    public gc9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(getContext());
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(30.0f));
        cw cwVar = new cw(context);
        Paint paint2 = new Paint(1);
        cwVar.b = paint2;
        cwVar.c = cwVar.getContext().getDrawable(2131231939);
        int i = svb.h5;
        paint2.setColor(svb.x0(null, i, false));
        this.b = cwVar;
        cwVar.setAlpha(0.0f);
        addView(gf0Var, n0f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(cwVar, n0f.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(svb.x0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - ul.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(svb.x0(null, svb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
