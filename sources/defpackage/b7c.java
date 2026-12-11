package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b7c implements e6, wh7, v02, ty7, pe9 {
    public final z7c a;

    public b7c(z7c z7cVar) {
        this.a = z7cVar;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        int i = kbdVar.a.f(519).d;
        z7c z7cVar = this.a;
        z7cVar.h1 = i;
        v7c v7cVar = z7cVar.s0;
        if (v7cVar != null) {
            v7cVar.setPadding(0, 0, 0, i);
        }
        d6c d6cVar = z7cVar.n;
        if (d6cVar != null) {
            ((TextView) d6cVar.d).setTranslationY((-z7cVar.h1) - z7cVar.g1);
        }
        z7cVar.h.setTranslationY(((-z7cVar.Y0) - z7cVar.h1) - z7cVar.g1);
        z7cVar.D0();
        return kbd.b;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        z7c z7cVar = this.a;
        z7cVar.V0.j(z7cVar.S0.b(), z, z2);
    }

    @Override
    public final void j(Canvas canvas, float f, Rect rect, Paint paint) {
        if (uma.f()) {
            z7c z7cVar = this.a;
            if (z7cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                z7cVar.j1.P(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(178);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override
    public final void g() {
    }

    @Override
    public final void n(float f) {
    }
}
