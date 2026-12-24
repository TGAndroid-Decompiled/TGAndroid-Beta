package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class gac extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final ora c;
    public final hbc d;

    public gac(hbc hbcVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = hbcVar;
                super(context);
                this.b = new RectF();
                this.c = new ora(hbcVar.a);
                return;
            default:
                this.d = hbcVar;
                this.b = new RectF();
                this.c = new ora(hbcVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ora oraVar = this.c;
        hbc hbcVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                l8c.H1(hbcVar.I0, hbcVar.C0, oraVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, oraVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                l8c.H1(hbcVar.J0, hbcVar.C0, oraVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, oraVar.b(1.0f, 1));
                return;
        }
    }
}
