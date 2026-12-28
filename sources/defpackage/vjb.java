package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class vjb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final wjb a;

    public vjb(wjb wjbVar) {
        this.a = wjbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        cjb cjbVar;
        wjb wjbVar = this.a;
        xjb xjbVar = wjbVar.i0;
        if (!wjbVar.e0 || (cjbVar = xjbVar.F0) == null || xjbVar.j0 != 0 || cjbVar.s || xjbVar.E0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = xjbVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        xjbVar.X1 = scaleFactor;
        xjbVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        xjbVar.F0.setZoom(xjbVar.X1);
        k1g k1gVar = xjbVar.Z0;
        if (k1gVar != null) {
            k1gVar.b(false, xjbVar.X1);
        }
        xjbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        wjb wjbVar = this.a;
        xjb xjbVar = wjbVar.i0;
        if (xjbVar.F0 != null && xjbVar.j0 == 0 && !xjbVar.O0) {
            wjbVar.e0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        wjb wjbVar = this.a;
        wjbVar.e0 = false;
        xjb xjbVar = wjbVar.i0;
        xjbVar.d(false);
        xjbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
