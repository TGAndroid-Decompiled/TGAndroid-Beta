package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class oub extends lub {
    public final nub a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final pub d;

    public oub(pub pubVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = pubVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        nub nubVar = new nub(this, a.b, cm.p);
        this.a = nubVar;
        nubVar.setMaxWidth(cm.q.x);
        nubVar.setIsVideo(false);
        nubVar.d(ztc.w0, tLObject.c);
        nubVar.setText(tLObject.a());
        nubVar.e(3, tL_mediaAreaWeather.color);
        nubVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        pub pubVar = this.d;
        double d = pubVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = pubVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + pubVar.b), (float) (d4 + pubVar.c));
        nub nubVar = this.a;
        float min = Math.min(f2 / ((nubVar.getWidthInternal() - nubVar.getPaddingLeft()) - nubVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((nubVar.getHeightInternal() - nubVar.getPaddingTop()) - nubVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - nubVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - nubVar.getPaddingTop());
        nubVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        nub nubVar = this.a;
        if (z) {
            nubVar.O = true;
            if (nubVar.P) {
                nubVar.s.H();
                return;
            } else {
                nubVar.r.H();
                return;
            }
        }
        nubVar.O = false;
        nubVar.r.J();
        nubVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
