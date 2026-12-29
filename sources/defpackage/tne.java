package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class tne extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final xia c;
    public final ooe d;

    public tne(ooe ooeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = ooeVar;
                super(context);
                this.b = new RectF();
                this.c = new xia(ooeVar.a);
                return;
            default:
                this.d = ooeVar;
                this.b = new RectF();
                this.c = new xia(ooeVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xia xiaVar = this.c;
        ooe ooeVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yle.H1(ooeVar.I0, ooeVar.C0, xiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xiaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yle.H1(ooeVar.J0, ooeVar.C0, xiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xiaVar.b(1.0f, 1));
                return;
        }
    }
}
