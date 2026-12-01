package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class oub extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final pvb c;

    public oub(pvb pvbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = pvbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = pvbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        pvb pvbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                oub oubVar = pvbVar.F0;
                fvb fvbVar = pvbVar.z0;
                qub qubVar = pvbVar.a;
                zsb.s(oubVar, fvbVar, qubVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, qubVar.e("paintChatActionBackground"));
                if (zsb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, qubVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                oub oubVar2 = pvbVar.G0;
                fvb fvbVar2 = pvbVar.z0;
                qub qubVar2 = pvbVar.a;
                zsb.s(oubVar2, fvbVar2, qubVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, qubVar2.e("paintChatActionBackground"));
                if (zsb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, qubVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
