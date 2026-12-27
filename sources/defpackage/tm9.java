package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tm9 extends FrameLayout implements hrd {
    public final vg0 a;
    public final hx b;
    public final Paint c;
    public TLRPC.Chat d;
    public final je0 e;

    public tm9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(getContext());
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(30.0f));
        hx hxVar = new hx(context);
        Paint paint2 = new Paint(1);
        hxVar.b = paint2;
        hxVar.c = hxVar.getContext().getDrawable(2131231945);
        int i = ord.b5;
        paint2.setColor(ord.v0(null, i, false));
        this.b = hxVar;
        hxVar.setAlpha(0.0f);
        addView(vg0Var, tzg.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(hxVar, tzg.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(ord.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - an.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(ord.v0(null, ord.b5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
