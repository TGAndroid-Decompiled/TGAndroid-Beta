package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class uke extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final dha c;
    public final ple d;

    public uke(ple pleVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = pleVar;
                super(context);
                this.b = new RectF();
                this.c = new dha(pleVar.a);
                return;
            default:
                this.d = pleVar;
                this.b = new RectF();
                this.c = new dha(pleVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        dha dhaVar = this.c;
        ple pleVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                aje.H1(pleVar.I0, pleVar.C0, dhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dhaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                aje.H1(pleVar.J0, pleVar.C0, dhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dhaVar.b(1.0f, 1));
                return;
        }
    }
}
