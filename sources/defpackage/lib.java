package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class lib extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final oib c;

    public lib(oib oibVar, Context context) {
        super(context);
        this.c = oibVar;
        this.a = new Path();
        this.b = new RectF();
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.addRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), Path.Direction.CW);
        mib mibVar = this.c.f;
        if (mibVar != null) {
            mibVar.setMaxWidth(getMeasuredWidth() - nm.M(32.0f));
        }
    }
}
