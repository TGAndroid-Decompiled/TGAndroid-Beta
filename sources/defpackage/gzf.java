package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
public final class gzf extends ml3 {
    public final ShapeDrawable K;
    public final wzf L;

    public gzf(wzf wzfVar, Context context) {
        super(context);
        this.L = wzfVar;
        this.K = ave.Z(pm.M(22.0f), wzfVar.getThemedColor(ave.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(ave.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
