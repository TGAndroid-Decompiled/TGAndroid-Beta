package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class eqb extends ly7 {
    public final fqb z0;

    public eqb(fqb fqbVar, Context context) {
        super(13, null, context);
        this.z0 = fqbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = vxb.v0(null, vxb.d5, false);
        fqb fqbVar = this.z0;
        Paint paint = fqbVar.e;
        if (v0 != fqbVar.a) {
            fqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(vxb.v0(null, vxb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
