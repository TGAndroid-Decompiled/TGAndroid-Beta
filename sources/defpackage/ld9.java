package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ld9 extends FrameLayout implements fwb {
    public final lf0 a;
    public final hw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final zc0 e;

    public ld9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new zc0((iwb) null);
        lf0 lf0Var = new lf0(getContext());
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(30.0f));
        hw hwVar = new hw(context);
        Paint paint2 = new Paint(1);
        hwVar.b = paint2;
        hwVar.c = hwVar.getContext().getDrawable(2131231940);
        int i = nwb.h5;
        paint2.setColor(nwb.x0(null, i, false));
        this.b = hwVar;
        hwVar.setAlpha(0.0f);
        addView(lf0Var, k1f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(hwVar, k1f.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(nwb.x0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(nwb.x0(null, nwb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
