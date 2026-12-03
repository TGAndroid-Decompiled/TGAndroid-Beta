package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class kib extends hib {
    public final jib a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final lib d;

    public kib(lib libVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = libVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        jib jibVar = new jib(this, a.b, ol.p);
        this.a = jibVar;
        jibVar.setMaxWidth(ol.q.x);
        jibVar.setIsVideo(false);
        jibVar.d(xgc.t0, tLObject.c);
        jibVar.setText(tLObject.a());
        jibVar.e(3, tL_mediaAreaWeather.color);
        jibVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        lib libVar = this.d;
        double d = libVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = libVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + libVar.b), (float) (d4 + libVar.c));
        jib jibVar = this.a;
        float min = Math.min(f2 / ((jibVar.getWidthInternal() - jibVar.getPaddingLeft()) - jibVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((jibVar.getHeightInternal() - jibVar.getPaddingTop()) - jibVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - jibVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - jibVar.getPaddingTop());
        jibVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        jib jibVar = this.a;
        if (z) {
            jibVar.L = true;
            if (jibVar.M) {
                jibVar.s.I();
                return;
            } else {
                jibVar.r.I();
                return;
            }
        }
        jibVar.L = false;
        jibVar.r.K();
        jibVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
