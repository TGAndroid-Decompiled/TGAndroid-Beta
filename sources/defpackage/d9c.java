package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class d9c implements e6, xi7, v02, wz7, vf9 {
    public final bac a;

    public d9c(bac bacVar) {
        this.a = bacVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override
    public final void d(boolean z, boolean z2) {
        bac bacVar = this.a;
        bacVar.V0.j(bacVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo5g(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (hoa.f()) {
            bac bacVar = this.a;
            if (bacVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                bacVar.j1.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final pdd r1(View view, pdd pddVar) {
        int i = pddVar.a.f(519).d;
        bac bacVar = this.a;
        bacVar.h1 = i;
        x9c x9cVar = bacVar.s0;
        if (x9cVar != null) {
            x9cVar.setPadding(0, 0, 0, i);
        }
        f8c f8cVar = bacVar.n;
        if (f8cVar != null) {
            ((TextView) f8cVar.d).setTranslationY((-bacVar.h1) - bacVar.g1);
        }
        bacVar.h.setTranslationY(((-bacVar.Y0) - bacVar.h1) - bacVar.g1);
        bacVar.D0();
        return pdd.b;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h(float f) {
    }
}
