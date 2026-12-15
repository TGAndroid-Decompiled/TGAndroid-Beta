package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class vlb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final wlb a;

    public vlb(wlb wlbVar) {
        this.a = wlbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        clb clbVar;
        wlb wlbVar = this.a;
        xlb xlbVar = wlbVar.f0;
        if (!wlbVar.b0 || (clbVar = xlbVar.C0) == null || xlbVar.g0 != 0 || clbVar.s || xlbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = xlbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        xlbVar.U1 = scaleFactor;
        xlbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        xlbVar.C0.setZoom(xlbVar.U1);
        sed sedVar = xlbVar.W0;
        if (sedVar != null) {
            sedVar.b(false, xlbVar.U1);
        }
        xlbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        wlb wlbVar = this.a;
        xlb xlbVar = wlbVar.f0;
        if (xlbVar.C0 != null && xlbVar.g0 == 0 && !xlbVar.L0) {
            wlbVar.b0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        wlb wlbVar = this.a;
        wlbVar.b0 = false;
        xlb xlbVar = wlbVar.f0;
        xlbVar.d(false);
        xlbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
