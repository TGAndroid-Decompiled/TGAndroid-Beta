package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class aw extends View {
    public final bw a;

    public aw(bw bwVar, Activity activity) {
        super(activity);
        this.a = bwVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        bw bwVar = this.a;
        if (bwVar.e == null) {
            return;
        }
        int b = bwVar.c.b();
        int M2 = ol.M(4.0f) + cn9.y(6.0f, b - 1, ol.M(7.0f) * b);
        float f = bwVar.x + bwVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = ol.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - ol.M(8.0f)) / 2) / M3;
            M = ol.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < bwVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (ol.M(1.0f) * max) + ol.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(ol.M(4.0f) + M + (ol.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
