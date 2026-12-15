package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class mib extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final pib c;

    public mib(pib pibVar, Context context) {
        super(context);
        this.c = pibVar;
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
        this.a.addRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), Path.Direction.CW);
        nib nibVar = this.c.f;
        if (nibVar != null) {
            nibVar.setMaxWidth(getMeasuredWidth() - bm.M(32.0f));
        }
    }
}
