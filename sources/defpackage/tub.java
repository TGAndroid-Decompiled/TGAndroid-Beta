package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class tub extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final uvb c;

    public tub(uvb uvbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = uvbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = uvbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        uvb uvbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                tub tubVar = uvbVar.F0;
                kvb kvbVar = uvbVar.z0;
                vub vubVar = uvbVar.a;
                etb.s(tubVar, kvbVar, vubVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar.e("paintChatActionBackground"));
                if (etb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                tub tubVar2 = uvbVar.G0;
                kvb kvbVar2 = uvbVar.z0;
                vub vubVar2 = uvbVar.a;
                etb.s(tubVar2, kvbVar2, vubVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar2.e("paintChatActionBackground"));
                if (etb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
