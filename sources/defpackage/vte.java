package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class vte implements d6, ti7, s02, c08, bf9 {
    public final uue a;

    public vte(uue uueVar) {
        this.a = uueVar;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override
    public final void c(boolean z, boolean z2) {
        uue uueVar = this.a;
        uueVar.Y0.j(uueVar.V0.f(), z, z2);
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        if (fna.f()) {
            uue uueVar = this.a;
            if (uueVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                uueVar.m1.n(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final g0g q1(View view, g0g g0gVar) {
        int i = g0gVar.a.f(519).d;
        uue uueVar = this.a;
        uueVar.k1 = i;
        que queVar = uueVar.v0;
        if (queVar != null) {
            queVar.setPadding(0, 0, 0, i);
        }
        xse xseVar = uueVar.n;
        if (xseVar != null) {
            ((TextView) xseVar.d).setTranslationY((-uueVar.k1) - uueVar.j1);
        }
        uueVar.h.setTranslationY(((-uueVar.b1) - uueVar.k1) - uueVar.j1);
        uueVar.K0();
        return g0g.b;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void p(float f) {
    }
}
