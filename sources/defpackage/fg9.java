package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class fg9 extends FrameLayout implements h0c {
    public final mf0 a;
    public final hw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final ad0 e;

    public fg9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new ad0((k0c) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(30.0f));
        hw hwVar = new hw(context);
        Paint paint2 = new Paint(1);
        hwVar.b = paint2;
        hwVar.c = hwVar.getContext().getDrawable(2131231944);
        int i = p0c.b5;
        paint2.setColor(p0c.v0(null, i, false));
        this.b = hwVar;
        hwVar.setAlpha(0.0f);
        addView(mf0Var, n6f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(hwVar, n6f.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(p0c.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(p0c.v0(null, p0c.b5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
