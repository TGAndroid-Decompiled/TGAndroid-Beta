package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class rvb extends ovb {
    public final qvb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final svb d;

    public rvb(svb svbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = svbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        qvb qvbVar = new qvb(this, a.b, cn.p);
        this.a = qvbVar;
        qvbVar.setMaxWidth(cn.q.x);
        qvbVar.setIsVideo(false);
        qvbVar.d(yuc.w0, tLObject.c);
        qvbVar.setText(tLObject.a());
        qvbVar.e(3, tL_mediaAreaWeather.color);
        qvbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        svb svbVar = this.d;
        double d = svbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = svbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + svbVar.b), (float) (d4 + svbVar.c));
        qvb qvbVar = this.a;
        float min = Math.min(f2 / ((qvbVar.getWidthInternal() - qvbVar.getPaddingLeft()) - qvbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((qvbVar.getHeightInternal() - qvbVar.getPaddingTop()) - qvbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - qvbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - qvbVar.getPaddingTop());
        qvbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        qvb qvbVar = this.a;
        if (z) {
            qvbVar.O = true;
            if (qvbVar.P) {
                qvbVar.s.H();
                return;
            } else {
                qvbVar.r.H();
                return;
            }
        }
        qvbVar.O = false;
        qvbVar.r.J();
        qvbVar.s.J();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
