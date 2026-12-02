package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class lib extends iib {
    public final kib a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final mib d;

    public lib(mib mibVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = mibVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        kib kibVar = new kib(this, a.b, ol.p);
        this.a = kibVar;
        kibVar.setMaxWidth(ol.q.x);
        kibVar.setIsVideo(false);
        kibVar.d(ygc.t0, tLObject.c);
        kibVar.setText(tLObject.a());
        kibVar.e(3, tL_mediaAreaWeather.color);
        kibVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        mib mibVar = this.d;
        double d = mibVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = mibVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + mibVar.b), (float) (d4 + mibVar.c));
        kib kibVar = this.a;
        float min = Math.min(f2 / ((kibVar.getWidthInternal() - kibVar.getPaddingLeft()) - kibVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((kibVar.getHeightInternal() - kibVar.getPaddingTop()) - kibVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - kibVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - kibVar.getPaddingTop());
        kibVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        kib kibVar = this.a;
        if (z) {
            kibVar.L = true;
            if (kibVar.M) {
                kibVar.s.I();
                return;
            } else {
                kibVar.r.I();
                return;
            }
        }
        kibVar.L = false;
        kibVar.r.K();
        kibVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
