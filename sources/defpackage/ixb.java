package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class ixb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final jyb c;

    public ixb(jyb jybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = jybVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = jybVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        jyb jybVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ixb ixbVar = jybVar.F0;
                zxb zxbVar = jybVar.z0;
                kxb kxbVar = jybVar.a;
                svb.s(ixbVar, zxbVar, kxbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar.e("paintChatActionBackground"));
                if (svb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ixb ixbVar2 = jybVar.G0;
                zxb zxbVar2 = jybVar.z0;
                kxb kxbVar2 = jybVar.a;
                svb.s(ixbVar2, zxbVar2, kxbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar2.e("paintChatActionBackground"));
                if (svb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, kxbVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
