package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class gfb extends dfb {
    public final ffb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final hfb d;

    public gfb(hfb hfbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = hfbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        ffb ffbVar = new ffb(this, a.b, gl.p);
        this.a = ffbVar;
        ffbVar.setMaxWidth(gl.q.x);
        ffbVar.setIsVideo(false);
        ffbVar.d(pdc.t0, tLObject.c);
        ffbVar.setText(tLObject.a());
        ffbVar.e(3, tL_mediaAreaWeather.color);
        ffbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        hfb hfbVar = this.d;
        double d = hfbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = hfbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + hfbVar.b), (float) (d4 + hfbVar.c));
        ffb ffbVar = this.a;
        float min = Math.min(f2 / ((ffbVar.getWidthInternal() - ffbVar.getPaddingLeft()) - ffbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((ffbVar.getHeightInternal() - ffbVar.getPaddingTop()) - ffbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - ffbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - ffbVar.getPaddingTop());
        ffbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        ffb ffbVar = this.a;
        if (z) {
            ffbVar.L = true;
            if (ffbVar.M) {
                ffbVar.s.I();
                return;
            } else {
                ffbVar.r.I();
                return;
            }
        }
        ffbVar.L = false;
        ffbVar.r.K();
        ffbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
