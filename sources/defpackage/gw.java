package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class gw extends View {
    public final hw a;

    public gw(hw hwVar, Activity activity) {
        super(activity);
        this.a = hwVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        hw hwVar = this.a;
        if (hwVar.e == null) {
            return;
        }
        int b = hwVar.c.b();
        int M2 = ul.M(4.0f) + to9.y(6.0f, b - 1, ul.M(7.0f) * b);
        float f = hwVar.x + hwVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = ul.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - ul.M(8.0f)) / 2) / M3;
            M = ul.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < hwVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (ul.M(1.0f) * max) + ul.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(ul.M(4.0f) + M + (ul.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
