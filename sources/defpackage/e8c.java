package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class e8c extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final xpa c;
    public final f9c d;

    public e8c(f9c f9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = f9cVar;
                super(context);
                this.b = new RectF();
                this.c = new xpa(f9cVar.a);
                return;
            default:
                this.d = f9cVar;
                this.b = new RectF();
                this.c = new xpa(f9cVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xpa xpaVar = this.c;
        f9c f9cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                j6c.G1(f9cVar.I0, f9cVar.C0, xpaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xpaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                j6c.G1(f9cVar.J0, f9cVar.C0, xpaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xpaVar.b(1.0f, 1));
                return;
        }
    }
}
