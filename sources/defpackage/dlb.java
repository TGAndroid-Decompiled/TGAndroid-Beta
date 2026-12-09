package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class dlb extends alb {
    public final clb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final elb d;

    public dlb(elb elbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = elbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        clb clbVar = new clb(this, a.b, bm.p);
        this.a = clbVar;
        clbVar.setMaxWidth(bm.q.x);
        clbVar.setIsVideo(false);
        clbVar.d(njc.t0, tLObject.c);
        clbVar.setText(tLObject.a());
        clbVar.e(3, tL_mediaAreaWeather.color);
        clbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        elb elbVar = this.d;
        double d = elbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = elbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + elbVar.b), (float) (d4 + elbVar.c));
        clb clbVar = this.a;
        float min = Math.min(f2 / ((clbVar.getWidthInternal() - clbVar.getPaddingLeft()) - clbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((clbVar.getHeightInternal() - clbVar.getPaddingTop()) - clbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - clbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - clbVar.getPaddingTop());
        clbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        clb clbVar = this.a;
        if (z) {
            clbVar.L = true;
            if (clbVar.M) {
                clbVar.s.I();
                return;
            } else {
                clbVar.r.I();
                return;
            }
        }
        clbVar.L = false;
        clbVar.r.K();
        clbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
