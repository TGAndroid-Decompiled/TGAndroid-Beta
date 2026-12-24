package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
public final class tdd extends jq3 {
    public final ShapeDrawable K;
    public final ied L;

    public tdd(ied iedVar, Context context) {
        super(context);
        this.L = iedVar;
        this.K = l8c.Z(cn.M(22.0f), iedVar.getThemedColor(l8c.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int ceil = (int) Math.ceil(getMetadata().g.a);
        if (ceil > 0) {
            ShapeDrawable shapeDrawable = this.K;
            shapeDrawable.getPaint().setColor(this.L.getThemedColor(l8c.X5));
            shapeDrawable.setBounds(0, 0, getWidth(), ceil);
            shapeDrawable.setAlpha((int) (getMetadata().c.a * 255.0f));
            shapeDrawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }
}
