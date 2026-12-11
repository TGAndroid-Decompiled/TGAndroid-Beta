package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.o;
public final class kw extends View {
    public final lw a;

    public kw(lw lwVar, Activity activity) {
        super(activity);
        this.a = lwVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        lw lwVar = this.a;
        if (lwVar.e == null) {
            return;
        }
        int b = lwVar.c.b();
        int M2 = am.M(4.0f) + gp9.y(6.0f, b - 1, am.M(7.0f) * b);
        float f = lwVar.x + lwVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = am.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - am.M(8.0f)) / 2) / M3;
            M = am.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < lwVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (am.M(1.0f) * max) + am.M(2.0f);
            o.D1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(am.M(4.0f) + M + (am.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, o.D1);
        }
        canvas.restore();
    }
}
