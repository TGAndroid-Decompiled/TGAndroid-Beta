package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class nx extends View {
    public final ox a;

    public nx(ox oxVar, Activity activity) {
        super(activity);
        this.a = oxVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        ox oxVar = this.a;
        if (oxVar.e == null) {
            return;
        }
        int b = oxVar.c.b();
        int M2 = cn.M(4.0f) + dg9.y(6.0f, b - 1, cn.M(7.0f) * b);
        float f = oxVar.x + oxVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = cn.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - cn.M(8.0f)) / 2) / M3;
            M = cn.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < oxVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (cn.M(1.0f) * max) + cn.M(2.0f);
            o.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(cn.M(4.0f) + M + (cn.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.G1);
        }
        canvas.restore();
    }
}
