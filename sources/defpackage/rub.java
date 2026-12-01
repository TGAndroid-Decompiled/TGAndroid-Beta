package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class rub extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final svb c;

    public rub(svb svbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = svbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = svbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        svb svbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rub rubVar = svbVar.F0;
                ivb ivbVar = svbVar.z0;
                tub tubVar = svbVar.a;
                ctb.s(rubVar, ivbVar, tubVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tubVar.e("paintChatActionBackground"));
                if (ctb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tubVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rub rubVar2 = svbVar.G0;
                ivb ivbVar2 = svbVar.z0;
                tub tubVar2 = svbVar.a;
                ctb.s(rubVar2, ivbVar2, tubVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tubVar2.e("paintChatActionBackground"));
                if (ctb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tubVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
