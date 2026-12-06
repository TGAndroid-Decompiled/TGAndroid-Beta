package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class n6c implements e6, ch7, u02, by7, td9 {
    public final l7c a;

    public n6c(l7c l7cVar) {
        this.a = l7cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override
    public final boolean mo5c(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        l7c l7cVar = this.a;
        l7cVar.V0.j(l7cVar.S0.b(), z, z2);
    }

    @Override
    public final void h(Canvas canvas, float f, Rect rect, Paint paint) {
        if (fma.f()) {
            l7c l7cVar = this.a;
            if (l7cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                l7cVar.j1.B(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final zad w0(View view, zad zadVar) {
        int i = zadVar.a.f(519).d;
        l7c l7cVar = this.a;
        l7cVar.h1 = i;
        h7c h7cVar = l7cVar.s0;
        if (h7cVar != null) {
            h7cVar.setPadding(0, 0, 0, i);
        }
        p5c p5cVar = l7cVar.n;
        if (p5cVar != null) {
            ((TextView) p5cVar.d).setTranslationY((-l7cVar.h1) - l7cVar.g1);
        }
        l7cVar.h.setTranslationY(((-l7cVar.Y0) - l7cVar.h1) - l7cVar.g1);
        l7cVar.C0();
        return zad.b;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o(float f) {
    }
}
