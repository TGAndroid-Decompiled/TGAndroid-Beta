package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
public final class grf extends dn3 {
    public final ShapeDrawable K;
    public final wrf L;

    public grf(wrf wrfVar, Context context) {
        super(context);
        this.L = wrfVar;
        this.K = yle.Z(nm.M(22.0f), wrfVar.getThemedColor(yle.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(yle.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
