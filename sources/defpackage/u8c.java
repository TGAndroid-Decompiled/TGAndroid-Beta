package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u8c implements e6, ti7, v02, sz7, rf9 {
    public final s9c a;

    public u8c(s9c s9cVar) {
        this.a = s9cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override
    public final void d(boolean z, boolean z2) {
        s9c s9cVar = this.a;
        s9cVar.V0.j(s9cVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo23g(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (doa.f()) {
            s9c s9cVar = this.a;
            if (s9cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                s9cVar.j1.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final edd r1(View view, edd eddVar) {
        int i = eddVar.a.f(519).d;
        s9c s9cVar = this.a;
        s9cVar.h1 = i;
        o9c o9cVar = s9cVar.s0;
        if (o9cVar != null) {
            o9cVar.setPadding(0, 0, 0, i);
        }
        w7c w7cVar = s9cVar.n;
        if (w7cVar != null) {
            ((TextView) w7cVar.d).setTranslationY((-s9cVar.h1) - s9cVar.g1);
        }
        s9cVar.h.setTranslationY(((-s9cVar.Y0) - s9cVar.h1) - s9cVar.g1);
        s9cVar.D0();
        return edd.b;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }
}
