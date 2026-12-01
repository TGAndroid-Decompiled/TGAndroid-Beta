package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class nv extends View {
    public final ov a;

    public nv(ov ovVar, Activity activity) {
        super(activity);
        this.a = ovVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        ov ovVar = this.a;
        if (ovVar.e == null) {
            return;
        }
        int b = ovVar.c.b();
        int M2 = gl.M(4.0f) + mm9.y(6.0f, b - 1, gl.M(7.0f) * b);
        float f = ovVar.x + ovVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = gl.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - gl.M(8.0f)) / 2) / M3;
            M = gl.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < ovVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (gl.M(1.0f) * max) + gl.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(gl.M(4.0f) + M + (gl.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
