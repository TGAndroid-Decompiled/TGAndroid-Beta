package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class hkb extends ekb {
    public final gkb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final ikb d;

    public hkb(ikb ikbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = ikbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        gkb gkbVar = new gkb(this, a.b, ul.p);
        this.a = gkbVar;
        gkbVar.setMaxWidth(ul.q.x);
        gkbVar.setIsVideo(false);
        gkbVar.d(uic.t0, tLObject.c);
        gkbVar.setText(tLObject.a());
        gkbVar.e(3, tL_mediaAreaWeather.color);
        gkbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        ikb ikbVar = this.d;
        double d = ikbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = ikbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + ikbVar.b), (float) (d4 + ikbVar.c));
        gkb gkbVar = this.a;
        float min = Math.min(f2 / ((gkbVar.getWidthInternal() - gkbVar.getPaddingLeft()) - gkbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((gkbVar.getHeightInternal() - gkbVar.getPaddingTop()) - gkbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - gkbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - gkbVar.getPaddingTop());
        gkbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        gkb gkbVar = this.a;
        if (z) {
            gkbVar.L = true;
            if (gkbVar.M) {
                gkbVar.s.I();
                return;
            } else {
                gkbVar.r.I();
                return;
            }
        }
        gkbVar.L = false;
        gkbVar.r.K();
        gkbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
