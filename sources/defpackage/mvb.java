package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class mvb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final nwb c;

    public mvb(nwb nwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = nwbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = nwbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nwb nwbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mvb mvbVar = nwbVar.F0;
                dwb dwbVar = nwbVar.z0;
                ovb ovbVar = nwbVar.a;
                xtb.s(mvbVar, dwbVar, ovbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar.e("paintChatActionBackground"));
                if (xtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mvb mvbVar2 = nwbVar.G0;
                dwb dwbVar2 = nwbVar.z0;
                ovb ovbVar2 = nwbVar.a;
                xtb.s(mvbVar2, dwbVar2, ovbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar2.e("paintChatActionBackground"));
                if (xtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
