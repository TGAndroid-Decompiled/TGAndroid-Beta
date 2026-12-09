package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class h7c implements e6, ji7, y02, gz7, ye9 {
    public final f8c a;

    public h7c(f8c f8cVar) {
        this.a = f8cVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override
    public final boolean mo0c(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override
    public final void e(boolean z, boolean z2) {
        f8c f8cVar = this.a;
        f8cVar.V0.j(f8cVar.S0.b(), z, z2);
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        int i = sbdVar.a.f(519).d;
        f8c f8cVar = this.a;
        f8cVar.h1 = i;
        b8c b8cVar = f8cVar.s0;
        if (b8cVar != null) {
            b8cVar.setPadding(0, 0, 0, i);
        }
        j6c j6cVar = f8cVar.n;
        if (j6cVar != null) {
            ((TextView) j6cVar.d).setTranslationY((-f8cVar.h1) - f8cVar.g1);
        }
        f8cVar.h.setTranslationY(((-f8cVar.Y0) - f8cVar.h1) - f8cVar.g1);
        f8cVar.C0();
        return sbd.b;
    }

    @Override
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        if (bna.f()) {
            f8c f8cVar = this.a;
            if (f8cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                f8cVar.j1.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final void j() {
    }

    @Override
    public final void o(float f) {
    }
}
