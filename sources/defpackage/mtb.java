package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class mtb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final nub c;

    public mtb(nub nubVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = nubVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = nubVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nub nubVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mtb mtbVar = nubVar.F0;
                dub dubVar = nubVar.z0;
                otb otbVar = nubVar.a;
                xrb.s(mtbVar, dubVar, otbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar.d("paintChatActionBackground"));
                if (xrb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar.d("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mtb mtbVar2 = nubVar.G0;
                dub dubVar2 = nubVar.z0;
                otb otbVar2 = nubVar.a;
                xrb.s(mtbVar2, dubVar2, otbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar2.d("paintChatActionBackground"));
                if (xrb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar2.d("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
