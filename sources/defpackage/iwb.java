package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class iwb extends fwb {
    public final hwb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final jwb d;

    public iwb(jwb jwbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = jwbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        hwb hwbVar = new hwb(this, a.b, an.p);
        this.a = hwbVar;
        hwbVar.setMaxWidth(an.q.x);
        hwbVar.setIsVideo(false);
        hwbVar.d(mfe.w0, tLObject.c);
        hwbVar.setText(tLObject.a());
        hwbVar.e(3, tL_mediaAreaWeather.color);
        hwbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        jwb jwbVar = this.d;
        double d = jwbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = jwbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + jwbVar.b), (float) (d4 + jwbVar.c));
        hwb hwbVar = this.a;
        float min = Math.min(f2 / ((hwbVar.getWidthInternal() - hwbVar.getPaddingLeft()) - hwbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((hwbVar.getHeightInternal() - hwbVar.getPaddingTop()) - hwbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - hwbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - hwbVar.getPaddingTop());
        hwbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        hwb hwbVar = this.a;
        if (z) {
            hwbVar.O = true;
            if (hwbVar.P) {
                hwbVar.s.H();
                return;
            } else {
                hwbVar.r.H();
                return;
            }
        }
        hwbVar.O = false;
        hwbVar.r.J();
        hwbVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
