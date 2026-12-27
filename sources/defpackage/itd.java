package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class itd extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final gra c;
    public final jud d;

    public itd(jud judVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = judVar;
                super(context);
                this.b = new RectF();
                this.c = new gra(judVar.a);
                return;
            default:
                this.d = judVar;
                this.b = new RectF();
                this.c = new gra(judVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        gra graVar = this.c;
        jud judVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ord.H1(judVar.I0, judVar.C0, graVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, graVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ord.H1(judVar.J0, judVar.C0, graVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, graVar.b(1.0f, 1));
                return;
        }
    }
}
