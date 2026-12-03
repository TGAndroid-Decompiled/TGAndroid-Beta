package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ma6 extends ura {
    public final stb N0;
    public final la6 O0;
    public pa6 P0;

    public ma6(Context context, stb stbVar) {
        super(context);
        this.O0 = new la6(this);
        this.N0 = stbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.O0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma6.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
