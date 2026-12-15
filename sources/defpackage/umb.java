package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class umb extends rmb {
    public final tmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final vmb d;

    public umb(vmb vmbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = vmbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        tmb tmbVar = new tmb(this, a.b, bm.p);
        this.a = tmbVar;
        tmbVar.setMaxWidth(bm.q.x);
        tmbVar.setIsVideo(false);
        tmbVar.d(glc.t0, tLObject.c);
        tmbVar.setText(tLObject.a());
        tmbVar.e(3, tL_mediaAreaWeather.color);
        tmbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        vmb vmbVar = this.d;
        double d = vmbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = vmbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + vmbVar.b), (float) (d4 + vmbVar.c));
        tmb tmbVar = this.a;
        float min = Math.min(f2 / ((tmbVar.getWidthInternal() - tmbVar.getPaddingLeft()) - tmbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((tmbVar.getHeightInternal() - tmbVar.getPaddingTop()) - tmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - tmbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - tmbVar.getPaddingTop());
        tmbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        tmb tmbVar = this.a;
        if (z) {
            tmbVar.L = true;
            if (tmbVar.M) {
                tmbVar.s.I();
                return;
            } else {
                tmbVar.r.I();
                return;
            }
        }
        tmbVar.L = false;
        tmbVar.r.K();
        tmbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
