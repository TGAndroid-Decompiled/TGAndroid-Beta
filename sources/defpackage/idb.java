package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class idb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final ldb c;

    public idb(ldb ldbVar, Context context) {
        super(context);
        this.c = ldbVar;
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
        this.a.addRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), Path.Direction.CW);
        jdb jdbVar = this.c.f;
        if (jdbVar != null) {
            jdbVar.setMaxWidth(getMeasuredWidth() - gl.M(32.0f));
        }
    }
}
