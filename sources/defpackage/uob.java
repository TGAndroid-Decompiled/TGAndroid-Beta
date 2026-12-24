package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class uob extends rob {
    public final tob a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final vob d;

    public uob(vob vobVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = vobVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        tob tobVar = new tob(this, a.b, bm.p);
        this.a = tobVar;
        tobVar.setMaxWidth(bm.q.x);
        tobVar.setIsVideo(false);
        tobVar.d(znc.t0, tLObject.c);
        tobVar.setText(tLObject.a());
        tobVar.e(3, tL_mediaAreaWeather.color);
        tobVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        vob vobVar = this.d;
        double d = vobVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = vobVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + vobVar.b), (float) (d4 + vobVar.c));
        tob tobVar = this.a;
        float min = Math.min(f2 / ((tobVar.getWidthInternal() - tobVar.getPaddingLeft()) - tobVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((tobVar.getHeightInternal() - tobVar.getPaddingTop()) - tobVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - tobVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - tobVar.getPaddingTop());
        tobVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        tob tobVar = this.a;
        if (z) {
            tobVar.L = true;
            if (tobVar.M) {
                tobVar.s.H();
                return;
            } else {
                tobVar.r.H();
                return;
            }
        }
        tobVar.L = false;
        tobVar.r.J();
        tobVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
