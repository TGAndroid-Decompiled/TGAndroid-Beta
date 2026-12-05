package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class rfb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final ufb c;

    public rfb(ufb ufbVar, Context context) {
        super(context);
        this.c = ufbVar;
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
        this.a.addRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), Path.Direction.CW);
        sfb sfbVar = this.c.f;
        if (sfbVar != null) {
            sfbVar.setMaxWidth(getMeasuredWidth() - pl.M(32.0f));
        }
    }
}
