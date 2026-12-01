package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class ohb extends lhb {
    public final nhb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final phb d;

    public ohb(phb phbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = phbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        nhb nhbVar = new nhb(this, a.b, gl.p);
        this.a = nhbVar;
        nhbVar.setMaxWidth(gl.q.x);
        nhbVar.setIsVideo(false);
        nhbVar.d(yfc.t0, tLObject.c);
        nhbVar.setText(tLObject.a());
        nhbVar.e(3, tL_mediaAreaWeather.color);
        nhbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        phb phbVar = this.d;
        double d = phbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = phbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + phbVar.b), (float) (d4 + phbVar.c));
        nhb nhbVar = this.a;
        float min = Math.min(f2 / ((nhbVar.getWidthInternal() - nhbVar.getPaddingLeft()) - nhbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((nhbVar.getHeightInternal() - nhbVar.getPaddingTop()) - nhbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - nhbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - nhbVar.getPaddingTop());
        nhbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        nhb nhbVar = this.a;
        if (z) {
            nhbVar.L = true;
            if (nhbVar.M) {
                nhbVar.s.I();
                return;
            } else {
                nhbVar.r.I();
                return;
            }
        }
        nhbVar.L = false;
        nhbVar.r.K();
        nhbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
