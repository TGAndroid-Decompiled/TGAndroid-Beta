package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class fbb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final ibb c;

    public fbb(ibb ibbVar, Context context) {
        super(context);
        this.c = ibbVar;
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
        this.a.addRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), Path.Direction.CW);
        gbb gbbVar = this.c.f;
        if (gbbVar != null) {
            gbbVar.setMaxWidth(getMeasuredWidth() - hm.L(32.0f));
        }
    }
}
