package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class rsb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final stb c;

    public rsb(stb stbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = stbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = stbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        stb stbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rsb rsbVar = stbVar.F0;
                itb itbVar = stbVar.z0;
                tsb tsbVar = stbVar.a;
                brb.s(rsbVar, itbVar, tsbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar.d("paintChatActionBackground"));
                if (brb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar.d("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rsb rsbVar2 = stbVar.G0;
                itb itbVar2 = stbVar.z0;
                tsb tsbVar2 = stbVar.a;
                brb.s(rsbVar2, itbVar2, tsbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar2.d("paintChatActionBackground"));
                if (brb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar2.d("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
