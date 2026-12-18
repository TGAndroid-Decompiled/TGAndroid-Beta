package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
public final class gbd extends ep3 {
    public final ShapeDrawable K;
    public final vbd L;

    public gbd(vbd vbdVar, Context context) {
        super(context);
        this.L = vbdVar;
        this.K = j6c.Y(cm.M(22.0f), vbdVar.getThemedColor(j6c.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(j6c.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
