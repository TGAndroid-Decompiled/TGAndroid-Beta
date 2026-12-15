package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b9c implements e6, wi7, v02, vz7, uf9 {
    public final z9c a;

    public b9c(z9c z9cVar) {
        this.a = z9cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override
    public final void d(boolean z, boolean z2) {
        z9c z9cVar = this.a;
        z9cVar.V0.j(z9cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (goa.f()) {
            z9c z9cVar = this.a;
            if (z9cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                z9cVar.j1.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final ndd r1(View view, ndd nddVar) {
        int i = nddVar.a.f(519).d;
        z9c z9cVar = this.a;
        z9cVar.h1 = i;
        v9c v9cVar = z9cVar.s0;
        if (v9cVar != null) {
            v9cVar.setPadding(0, 0, 0, i);
        }
        d8c d8cVar = z9cVar.n;
        if (d8cVar != null) {
            ((TextView) d8cVar.d).setTranslationY((-z9cVar.h1) - z9cVar.g1);
        }
        z9cVar.h.setTranslationY(((-z9cVar.Y0) - z9cVar.h1) - z9cVar.g1);
        z9cVar.D0();
        return ndd.b;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }
}
