package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class lw extends View {
    public final mw a;

    public lw(mw mwVar, Activity activity) {
        super(activity);
        this.a = mwVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        mw mwVar = this.a;
        if (mwVar.e == null) {
            return;
        }
        int b = mwVar.c.b();
        int M2 = bm.M(4.0f) + nu9.y(6.0f, b - 1, bm.M(7.0f) * b);
        float f = mwVar.x + mwVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = bm.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - bm.M(8.0f)) / 2) / M3;
            M = bm.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < mwVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (bm.M(1.0f) * max) + bm.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(bm.M(4.0f) + M + (bm.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
