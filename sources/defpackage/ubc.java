package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ubc implements e6, bk7, o02, l18, sh9 {
    public final scc a;

    public ubc(scc sccVar) {
        this.a = sccVar;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        int i = bhdVar.a.f(519).d;
        scc sccVar = this.a;
        sccVar.h1 = i;
        occ occVar = sccVar.s0;
        if (occVar != null) {
            occVar.setPadding(0, 0, 0, i);
        }
        wac wacVar = sccVar.n;
        if (wacVar != null) {
            ((TextView) wacVar.d).setTranslationY((-sccVar.h1) - sccVar.g1);
        }
        sccVar.h.setTranslationY(((-sccVar.Y0) - sccVar.h1) - sccVar.g1);
        sccVar.D0();
        return bhd.b;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override
    public final void c(Canvas canvas, float f, Rect rect, Paint paint) {
        if (hqa.f()) {
            scc sccVar = this.a;
            if (sccVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                sccVar.j1.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final void d(boolean z, boolean z2) {
        scc sccVar = this.a;
        sccVar.V0.j(sccVar.S0.b(), z, z2);
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override
    public final void g() {
    }

    @Override
    public final void m(float f) {
    }
}
