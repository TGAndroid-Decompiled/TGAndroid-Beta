package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class rmb extends omb {
    public final qmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final smb d;

    public rmb(smb smbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = smbVar;
        this.b = tL_mediaAreaWeather;
        ?? tLObject = new TLObject();
        tLObject.c = tL_mediaAreaWeather.emoji;
        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
        qmb qmbVar = new qmb(this, a.b, bm.p);
        this.a = qmbVar;
        qmbVar.setMaxWidth(bm.q.x);
        qmbVar.setIsVideo(false);
        qmbVar.d(dlc.t0, tLObject.c);
        qmbVar.setText(tLObject.a());
        qmbVar.e(3, tL_mediaAreaWeather.color);
        qmbVar.f();
    }

    @Override
    public final void a(Canvas canvas, float f) {
        int widthInternal;
        int heightInternal;
        smb smbVar = this.d;
        double d = smbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        double d2 = (mediaAreaCoordinates.x * d) / 100.0d;
        double d3 = smbVar.e;
        double d4 = (mediaAreaCoordinates.y * d3) / 100.0d;
        float f2 = (float) ((d * mediaAreaCoordinates.w) / 100.0d);
        canvas.save();
        canvas.translate((float) (d2 + smbVar.b), (float) (d4 + smbVar.c));
        qmb qmbVar = this.a;
        float min = Math.min(f2 / ((qmbVar.getWidthInternal() - qmbVar.getPaddingLeft()) - qmbVar.getPaddingRight()), ((float) ((d3 * mediaAreaCoordinates.h) / 100.0d)) / ((qmbVar.getHeightInternal() - qmbVar.getPaddingTop()) - qmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-widthInternal) / 2.0f) - qmbVar.getPaddingLeft(), ((-heightInternal) / 2.0f) - qmbVar.getPaddingTop());
        qmbVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        qmb qmbVar = this.a;
        if (z) {
            qmbVar.L = true;
            if (qmbVar.M) {
                qmbVar.s.I();
                return;
            } else {
                qmbVar.r.I();
                return;
            }
        }
        qmbVar.L = false;
        qmbVar.r.K();
        qmbVar.s.K();
    }

    @Override
    public final void c(View view) {
        this.c = view;
    }
}
