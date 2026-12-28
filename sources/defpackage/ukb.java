package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
public final class ukb extends rkb {
    public final tkb a;
    public final hbc b;
    public View c;
    public final vkb d;

    public ukb(vkb vkbVar, hbc hbcVar) {
        this.d = vkbVar;
        this.b = hbcVar;
        ?? tLObject = new TLObject();
        tLObject.c = hbcVar.emoji;
        tLObject.d = (float) hbcVar.temperature_c;
        tkb tkbVar = new tkb(this, a.b, nm.p);
        this.a = tkbVar;
        tkbVar.setMaxWidth(nm.q.x);
        tkbVar.setIsVideo(false);
        tkbVar.d(b6f.w0, tLObject.c);
        tkbVar.setText(tLObject.a());
        tkbVar.e(3, hbcVar.color);
        tkbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        vkb vkbVar = this.d;
        double d = vkbVar.d;
        hbc hbcVar = this.b;
        vac vacVar = hbcVar.coordinates;
        double d2 = (vacVar.x * d) / 100.0d;
        double d3 = vkbVar.e;
        double d4 = (vacVar.y * d3) / 100.0d;
        float f2 = (float) ((d * vacVar.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + vkbVar.b), (float) (d4 + vkbVar.c));
        tkb tkbVar = this.a;
        float min = Math.min(f2 / ((tkbVar.getWidthInternal() - tkbVar.getPaddingLeft()) - tkbVar.getPaddingRight()), ((float) ((d3 * vacVar.h) / 100.0d)) / ((tkbVar.getHeightInternal() - tkbVar.getPaddingTop()) - tkbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = hbcVar.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - tkbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - tkbVar.getPaddingTop());
        tkbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        tkb tkbVar = this.a;
        if (z) {
            tkbVar.O = true;
            if (tkbVar.P) {
                tkbVar.s.H();
                return;
            } else {
                tkbVar.r.H();
                return;
            }
        }
        tkbVar.O = false;
        tkbVar.r.J();
        tkbVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
