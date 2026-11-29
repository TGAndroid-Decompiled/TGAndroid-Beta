package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class qeb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final reb a;

    public qeb(reb rebVar) {
        this.a = rebVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        xdb xdbVar;
        reb rebVar = this.a;
        seb sebVar = rebVar.u0;
        if (!rebVar.q0 || (xdbVar = sebVar.C0) == null || sebVar.g0 != 0 || xdbVar.s || sebVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = sebVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        sebVar.U1 = scaleFactor;
        sebVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        sebVar.C0.setZoom(sebVar.U1);
        a7d a7dVar = sebVar.W0;
        if (a7dVar != null) {
            a7dVar.b(false, sebVar.U1);
        }
        sebVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        reb rebVar = this.a;
        seb sebVar = rebVar.u0;
        if (sebVar.C0 != null && sebVar.g0 == 0 && !sebVar.L0) {
            rebVar.q0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        reb rebVar = this.a;
        rebVar.q0 = false;
        seb sebVar = rebVar.u0;
        sebVar.d(false);
        sebVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
