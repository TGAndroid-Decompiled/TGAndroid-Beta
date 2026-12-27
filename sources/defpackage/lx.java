package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class lx extends View {
    public final mx a;

    public lx(mx mxVar, Activity activity) {
        super(activity);
        this.a = mxVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        mx mxVar = this.a;
        if (mxVar.e == null) {
            return;
        }
        int b = mxVar.c.b();
        int M2 = an.M(4.0f) + de9.x(6.0f, b - 1, an.M(7.0f) * b);
        float f = mxVar.x + mxVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = an.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - an.M(8.0f)) / 2) / M3;
            M = an.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < mxVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (an.M(1.0f) * max) + an.M(2.0f);
            o.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(an.M(4.0f) + M + (an.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.G1);
        }
        canvas.restore();
    }
}
