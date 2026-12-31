package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
public final class t5f implements f6, sf7, pz1, lx7, ib9 {
    public final l6f a;

    public t5f(l6f l6fVar) {
        this.a = l6fVar;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        int i = qbgVar.a.f(519).d;
        l6f l6fVar = this.a;
        l6fVar.k1 = i;
        i6f i6fVar = l6fVar.v0;
        if (i6fVar != null) {
            i6fVar.setPadding(0, 0, 0, i);
        }
        w4f w4fVar = l6fVar.n;
        if (w4fVar != null) {
            ((TextView) w4fVar.d).setTranslationY((-l6fVar.k1) - l6fVar.j1);
        }
        l6fVar.h.setTranslationY(((-l6fVar.b1) - l6fVar.k1) - l6fVar.j1);
        l6fVar.K0();
        return qbg.b;
    }

    @Override
    public final void b(Canvas canvas, float f, Rect rect, Paint paint) {
        if (oia.f()) {
            l6f l6fVar = this.a;
            if (l6fVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                l6fVar.m1.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final boolean mo11e(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override
    public final boolean i(jxb jxbVar) {
        return this.a.S0(jxbVar);
    }

    @Override
    public final void j(boolean z, boolean z2) {
        l6f l6fVar = this.a;
        l6fVar.Y0.j(l6fVar.V0.f(), z, z2);
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h(float f) {
    }
}
