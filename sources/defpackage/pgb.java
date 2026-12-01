package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class pgb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final qgb a;

    public pgb(qgb qgbVar) {
        this.a = qgbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        wfb wfbVar;
        qgb qgbVar = this.a;
        rgb rgbVar = qgbVar.u0;
        if (!qgbVar.q0 || (wfbVar = rgbVar.C0) == null || rgbVar.g0 != 0 || wfbVar.s || rgbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = rgbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        rgbVar.U1 = scaleFactor;
        rgbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        rgbVar.C0.setZoom(rgbVar.U1);
        g9d g9dVar = rgbVar.W0;
        if (g9dVar != null) {
            g9dVar.b(false, rgbVar.U1);
        }
        rgbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        qgb qgbVar = this.a;
        rgb rgbVar = qgbVar.u0;
        if (rgbVar.C0 != null && rgbVar.g0 == 0 && !rgbVar.L0) {
            qgbVar.q0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        qgb qgbVar = this.a;
        qgbVar.q0 = false;
        rgb rgbVar = qgbVar.u0;
        rgbVar.d(false);
        rgbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
