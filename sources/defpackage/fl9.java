package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class fl9 extends FrameLayout implements c6c {
    public final xf0 a;
    public final jw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final ld0 e;

    public fl9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new ld0((f6c) null);
        xf0 xf0Var = new xf0(getContext());
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(30.0f));
        jw jwVar = new jw(context);
        Paint paint2 = new Paint(1);
        jwVar.b = paint2;
        jwVar.c = jwVar.getContext().getDrawable(2131231944);
        int i = j6c.b5;
        paint2.setColor(j6c.v0(null, i, false));
        this.b = jwVar;
        jwVar.setAlpha(0.0f);
        addView(xf0Var, zdf.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(jwVar, zdf.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(j6c.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - cm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(j6c.v0(null, j6c.b5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
