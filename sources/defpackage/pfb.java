package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class pfb extends mfb {
    public final ofb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final qfb d;

    public pfb(qfb qfbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = qfbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        ofb ofbVar = new ofb(this, a.b, hm.p);
        this.a = ofbVar;
        ofbVar.setMaxWidth(hm.q.x);
        ofbVar.setIsVideo(false);
        ofbVar.d(aec.t0, tLObject.c);
        ofbVar.setText(tLObject.a());
        ofbVar.e(3, tL_mediaAreaWeather.color);
        ofbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        qfb qfbVar = this.d;
        double d = qfbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = qfbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + qfbVar.b), (float) (d4 + qfbVar.c));
        ofb ofbVar = this.a;
        float min = Math.min(f2 / ((ofbVar.getWidthInternal() - ofbVar.getPaddingLeft()) - ofbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((ofbVar.getHeightInternal() - ofbVar.getPaddingTop()) - ofbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - ofbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - ofbVar.getPaddingTop());
        ofbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        ofb ofbVar = this.a;
        if (z) {
            ofbVar.L = true;
            if (ofbVar.M) {
                ofbVar.s.I();
                return;
            } else {
                ofbVar.r.I();
                return;
            }
        }
        ofbVar.L = false;
        ofbVar.r.K();
        ofbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
