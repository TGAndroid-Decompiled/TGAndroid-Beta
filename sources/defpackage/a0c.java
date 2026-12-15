package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class a0c extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final aia c;
    public final a1c d;

    public a0c(a1c a1cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = a1cVar;
                super(context);
                this.b = new RectF();
                this.c = new aia(a1cVar.a);
                return;
            default:
                this.d = a1cVar;
                this.b = new RectF();
                this.c = new aia(a1cVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        aia aiaVar = this.c;
        a1c a1cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                gyb.G1(a1cVar.F0, a1cVar.z0, aiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aiaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                gyb.G1(a1cVar.G0, a1cVar.z0, aiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aiaVar.b(1.0f, 1));
                return;
        }
    }
}
