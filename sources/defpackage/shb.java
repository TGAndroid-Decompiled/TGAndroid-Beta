package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class shb extends phb {
    public final rhb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final thb d;

    public shb(thb thbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = thbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        rhb rhbVar = new rhb(this, a.b, gl.p);
        this.a = rhbVar;
        rhbVar.setMaxWidth(gl.q.x);
        rhbVar.setIsVideo(false);
        rhbVar.d(dgc.t0, tLObject.c);
        rhbVar.setText(tLObject.a());
        rhbVar.e(3, tL_mediaAreaWeather.color);
        rhbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        thb thbVar = this.d;
        double d = thbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = thbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + thbVar.b), (float) (d4 + thbVar.c));
        rhb rhbVar = this.a;
        float min = Math.min(f2 / ((rhbVar.getWidthInternal() - rhbVar.getPaddingLeft()) - rhbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((rhbVar.getHeightInternal() - rhbVar.getPaddingTop()) - rhbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - rhbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - rhbVar.getPaddingTop());
        rhbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        rhb rhbVar = this.a;
        if (z) {
            rhbVar.L = true;
            if (rhbVar.M) {
                rhbVar.s.I();
                return;
            } else {
                rhbVar.r.I();
                return;
            }
        }
        rhbVar.L = false;
        rhbVar.r.K();
        rhbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
