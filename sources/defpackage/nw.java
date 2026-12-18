package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class nw extends View {
    public final ow a;

    public nw(ow owVar, Activity activity) {
        super(activity);
        this.a = owVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        ow owVar = this.a;
        if (owVar.e == null) {
            return;
        }
        int b = owVar.c.b();
        int M2 = cm.M(4.0f) + le9.y(6.0f, b - 1, cm.M(7.0f) * b);
        float f = owVar.x + owVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = cm.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - cm.M(8.0f)) / 2) / M3;
            M = cm.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < owVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (cm.M(1.0f) * max) + cm.M(2.0f);
            o.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(cm.M(4.0f) + M + (cm.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.G1);
        }
        canvas.restore();
    }
}
