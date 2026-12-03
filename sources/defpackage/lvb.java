package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class lvb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final mwb c;

    public lvb(mwb mwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = mwbVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = mwbVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        mwb mwbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lvb lvbVar = mwbVar.F0;
                cwb cwbVar = mwbVar.z0;
                nvb nvbVar = mwbVar.a;
                wtb.s(lvbVar, cwbVar, nvbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar.e("paintChatActionBackground"));
                if (wtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lvb lvbVar2 = mwbVar.G0;
                cwb cwbVar2 = mwbVar.z0;
                nvb nvbVar2 = mwbVar.a;
                wtb.s(lvbVar2, cwbVar2, nvbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar2.e("paintChatActionBackground"));
                if (wtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}
