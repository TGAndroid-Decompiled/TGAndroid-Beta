package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class ngb extends kgb {
    public final mgb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final ogb d;

    public ngb(ogb ogbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = ogbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        mgb mgbVar = new mgb(this, a.b, hl.p);
        this.a = mgbVar;
        mgbVar.setMaxWidth(hl.q.x);
        mgbVar.setIsVideo(false);
        mgbVar.d(wec.t0, tLObject.c);
        mgbVar.setText(tLObject.a());
        mgbVar.e(3, tL_mediaAreaWeather.color);
        mgbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        ogb ogbVar = this.d;
        double d = ogbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = ogbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + ogbVar.b), (float) (d4 + ogbVar.c));
        mgb mgbVar = this.a;
        float min = Math.min(f2 / ((mgbVar.getWidthInternal() - mgbVar.getPaddingLeft()) - mgbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((mgbVar.getHeightInternal() - mgbVar.getPaddingTop()) - mgbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - mgbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - mgbVar.getPaddingTop());
        mgbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        mgb mgbVar = this.a;
        if (z) {
            mgbVar.L = true;
            if (mgbVar.M) {
                mgbVar.s.I();
                return;
            } else {
                mgbVar.r.I();
                return;
            }
        }
        mgbVar.L = false;
        mgbVar.r.K();
        mgbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
