package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class ov extends View {
    public final pv a;

    public ov(pv pvVar, Activity activity) {
        super(activity);
        this.a = pvVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        pv pvVar = this.a;
        if (pvVar.e == null) {
            return;
        }
        int b = pvVar.c.b();
        int M2 = hl.M(4.0f) + jl9.y(6.0f, b - 1, hl.M(7.0f) * b);
        float f = pvVar.x + pvVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = hl.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - hl.M(8.0f)) / 2) / M3;
            M = hl.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < pvVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (hl.M(1.0f) * max) + hl.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(hl.M(4.0f) + M + (hl.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
