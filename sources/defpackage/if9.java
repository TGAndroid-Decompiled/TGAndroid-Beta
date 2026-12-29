package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class if9 extends FrameLayout implements rle {
    public final cg0 a;
    public final tw b;
    public final Paint c;
    public bxb d;
    public final sd0 e;

    public if9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new sd0((ule) null);
        cg0 cg0Var = new cg0(getContext());
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(30.0f));
        tw twVar = new tw(context);
        Paint paint2 = new Paint(1);
        twVar.b = paint2;
        twVar.c = twVar.getContext().getDrawable(2131231945);
        int i = yle.b5;
        paint2.setColor(yle.v0(null, i, false));
        this.b = twVar;
        twVar.setAlpha(0.0f);
        addView(cg0Var, euh.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(twVar, euh.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(yle.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - nm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(yle.v0(null, yle.b5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
