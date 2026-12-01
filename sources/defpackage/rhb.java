package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class rhb extends ohb {
    public final qhb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final shb d;

    public rhb(shb shbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = shbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        qhb qhbVar = new qhb(this, a.b, gl.p);
        this.a = qhbVar;
        qhbVar.setMaxWidth(gl.q.x);
        qhbVar.setIsVideo(false);
        qhbVar.d(bgc.t0, tLObject.c);
        qhbVar.setText(tLObject.a());
        qhbVar.e(3, tL_mediaAreaWeather.color);
        qhbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        shb shbVar = this.d;
        double d = shbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = shbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + shbVar.b), (float) (d4 + shbVar.c));
        qhb qhbVar = this.a;
        float min = Math.min(f2 / ((qhbVar.getWidthInternal() - qhbVar.getPaddingLeft()) - qhbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((qhbVar.getHeightInternal() - qhbVar.getPaddingTop()) - qhbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - qhbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - qhbVar.getPaddingTop());
        qhbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        qhb qhbVar = this.a;
        if (z) {
            qhbVar.L = true;
            if (qhbVar.M) {
                qhbVar.s.I();
                return;
            } else {
                qhbVar.r.I();
                return;
            }
        }
        qhbVar.L = false;
        qhbVar.r.K();
        qhbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
