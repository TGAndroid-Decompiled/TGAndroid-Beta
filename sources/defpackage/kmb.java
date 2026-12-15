package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class kmb extends hmb {
    public final jmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final lmb d;

    public kmb(lmb lmbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = lmbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        jmb jmbVar = new jmb(this, a.b, bm.p);
        this.a = jmbVar;
        jmbVar.setMaxWidth(bm.q.x);
        jmbVar.setIsVideo(false);
        jmbVar.d(wkc.t0, tLObject.c);
        jmbVar.setText(tLObject.a());
        jmbVar.e(3, tL_mediaAreaWeather.color);
        jmbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        lmb lmbVar = this.d;
        double d = lmbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = lmbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + lmbVar.b), (float) (d4 + lmbVar.c));
        jmb jmbVar = this.a;
        float min = Math.min(f2 / ((jmbVar.getWidthInternal() - jmbVar.getPaddingLeft()) - jmbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((jmbVar.getHeightInternal() - jmbVar.getPaddingTop()) - jmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - jmbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - jmbVar.getPaddingTop());
        jmbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        jmb jmbVar = this.a;
        if (z) {
            jmbVar.L = true;
            if (jmbVar.M) {
                jmbVar.s.I();
                return;
            } else {
                jmbVar.r.I();
                return;
            }
        }
        jmbVar.L = false;
        jmbVar.r.K();
        jmbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
