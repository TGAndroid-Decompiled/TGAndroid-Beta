package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class ofb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final pfb a;

    public ofb(pfb pfbVar) {
        this.a = pfbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        veb vebVar;
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        if (!pfbVar.q0 || (vebVar = qfbVar.C0) == null || qfbVar.g0 != 0 || vebVar.s || qfbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = qfbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        qfbVar.U1 = scaleFactor;
        qfbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        qfbVar.C0.setZoom(qfbVar.U1);
        g8d g8dVar = qfbVar.W0;
        if (g8dVar != null) {
            g8dVar.b(false, qfbVar.U1);
        }
        qfbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        if (qfbVar.C0 != null && qfbVar.g0 == 0 && !qfbVar.L0) {
            pfbVar.q0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        pfb pfbVar = this.a;
        pfbVar.q0 = false;
        qfb qfbVar = pfbVar.u0;
        qfbVar.d(false);
        qfbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
