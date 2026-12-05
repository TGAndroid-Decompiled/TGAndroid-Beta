package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class bw extends View {
    public final cw a;

    public bw(cw cwVar, Activity activity) {
        super(activity);
        this.a = cwVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        cw cwVar = this.a;
        if (cwVar.e == null) {
            return;
        }
        int b = cwVar.c.b();
        int M2 = pl.M(4.0f) + io9.y(6.0f, b - 1, pl.M(7.0f) * b);
        float f = cwVar.x + cwVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = pl.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - pl.M(8.0f)) / 2) / M3;
            M = pl.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < cwVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (pl.M(1.0f) * max) + pl.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(pl.M(4.0f) + M + (pl.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
