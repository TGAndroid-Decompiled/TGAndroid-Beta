package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class cyb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final dzb c;

    public cyb(dzb dzbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = dzbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = dzbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        dzb dzbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb cybVar = dzbVar.F0;
                tyb tybVar = dzbVar.z0;
                eyb eybVar = dzbVar.a;
                nwb.s(cybVar, tybVar, eybVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar.e("paintChatActionBackground"));
                if (nwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb cybVar2 = dzbVar.G0;
                tyb tybVar2 = dzbVar.z0;
                eyb eybVar2 = dzbVar.a;
                nwb.s(cybVar2, tybVar2, eybVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar2.e("paintChatActionBackground"));
                if (nwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
