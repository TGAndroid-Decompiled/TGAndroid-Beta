package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class j2c extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final wja c;
    public final k3c d;

    public j2c(k3c k3cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = k3cVar;
                super(context);
                this.b = new RectF();
                this.c = new wja(k3cVar.a);
                return;
            default:
                this.d = k3cVar;
                this.b = new RectF();
                this.c = new wja(k3cVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        wja wjaVar = this.c;
        k3c k3cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                p0c.G1(k3cVar.F0, k3cVar.z0, wjaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, wjaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                p0c.G1(k3cVar.G0, k3cVar.z0, wjaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, wjaVar.b(1.0f, 1));
                return;
        }
    }
}
