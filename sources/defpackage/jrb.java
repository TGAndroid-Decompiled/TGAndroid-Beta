package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class jrb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final mrb c;

    public jrb(mrb mrbVar, Context context) {
        super(context);
        this.c = mrbVar;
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
        this.a.addRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), Path.Direction.CW);
        krb krbVar = this.c.f;
        if (krbVar != null) {
            krbVar.setMaxWidth(getMeasuredWidth() - cn.M(32.0f));
        }
    }
}
