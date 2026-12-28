package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import org.telegram.ui.ActionBar.a;
public final class t5 extends r6 {
    public final a h;

    public t5(a aVar, Context context, a aVar2) {
        super(context, aVar2);
        this.h = aVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar = this.h;
        Paint paint = aVar.Q0;
        Rect rect = aVar.R0;
        if (aVar.P0 && this.a && aVar.x != 0) {
            rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
            paint.setColor(aVar.x);
            aVar.O0.l(canvas, 0.0f, rect, paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        a aVar = this.h;
        aVar.invalidate();
        Runnable runnable = aVar.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void setBackgroundColor(int i) {
        a aVar = this.h;
        aVar.x = i;
        if (!aVar.P0) {
            super.setBackgroundColor(i);
        }
    }
}
