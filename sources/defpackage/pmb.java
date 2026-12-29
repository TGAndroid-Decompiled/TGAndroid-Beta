package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
public final class pmb extends mmb {
    public final omb a;
    public final zdc b;
    public View c;
    public final qmb d;

    public pmb(qmb qmbVar, zdc zdcVar) {
        this.d = qmbVar;
        this.b = zdcVar;
        ?? tLObject = new TLObject();
        tLObject.c = zdcVar.emoji;
        tLObject.d = (float) zdcVar.temperature_c;
        omb ombVar = new omb(this, a.b, nm.p);
        this.a = ombVar;
        ombVar.setMaxWidth(nm.q.x);
        ombVar.setIsVideo(false);
        ombVar.d(t9f.w0, tLObject.c);
        ombVar.setText(tLObject.a());
        ombVar.e(3, zdcVar.color);
        ombVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        qmb qmbVar = this.d;
        double d = qmbVar.d;
        zdc zdcVar = this.b;
        ndc ndcVar = zdcVar.coordinates;
        double d2 = (ndcVar.x * d) / 100.0d;
        double d3 = qmbVar.e;
        double d4 = (ndcVar.y * d3) / 100.0d;
        float f2 = (float) ((d * ndcVar.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + qmbVar.b), (float) (d4 + qmbVar.c));
        omb ombVar = this.a;
        float min = Math.min(f2 / ((ombVar.getWidthInternal() - ombVar.getPaddingLeft()) - ombVar.getPaddingRight()), ((float) ((d3 * ndcVar.h) / 100.0d)) / ((ombVar.getHeightInternal() - ombVar.getPaddingTop()) - ombVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = zdcVar.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - ombVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - ombVar.getPaddingTop());
        ombVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        omb ombVar = this.a;
        if (z) {
            ombVar.O = true;
            if (ombVar.P) {
                ombVar.s.H();
                return;
            } else {
                ombVar.r.H();
                return;
            }
        }
        ombVar.O = false;
        ombVar.r.J();
        ombVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
