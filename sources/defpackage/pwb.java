package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class pwb extends mwb {
    public final owb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final qwb d;

    public pwb(qwb qwbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = qwbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        owb owbVar = new owb(this, a.b, cn.p);
        this.a = owbVar;
        owbVar.setMaxWidth(cn.q.x);
        owbVar.setIsVideo(false);
        owbVar.d(hwc.w0, tLObject.c);
        owbVar.setText(tLObject.a());
        owbVar.e(3, tL_mediaAreaWeather.color);
        owbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        qwb qwbVar = this.d;
        double d = qwbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = qwbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + qwbVar.b), (float) (d4 + qwbVar.c));
        owb owbVar = this.a;
        float min = Math.min(f2 / ((owbVar.getWidthInternal() - owbVar.getPaddingLeft()) - owbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((owbVar.getHeightInternal() - owbVar.getPaddingTop()) - owbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - owbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - owbVar.getPaddingTop());
        owbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        owb owbVar = this.a;
        if (z) {
            owbVar.O = true;
            if (owbVar.P) {
                owbVar.s.H();
                return;
            } else {
                owbVar.r.H();
                return;
            }
        }
        owbVar.O = false;
        owbVar.r.J();
        owbVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
