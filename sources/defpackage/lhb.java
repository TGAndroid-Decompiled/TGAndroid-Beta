package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class lhb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final mhb a;

    public lhb(mhb mhbVar) {
        this.a = mhbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        sgb sgbVar;
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        if (!mhbVar.u0 || (sgbVar = nhbVar.C0) == null || nhbVar.g0 != 0 || sgbVar.s || nhbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = nhbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        nhbVar.U1 = scaleFactor;
        nhbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        nhbVar.C0.setZoom(nhbVar.U1);
        iad iadVar = nhbVar.W0;
        if (iadVar != null) {
            iadVar.b(false, nhbVar.U1);
        }
        nhbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        if (nhbVar.C0 != null && nhbVar.g0 == 0 && !nhbVar.L0) {
            mhbVar.u0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        mhb mhbVar = this.a;
        mhbVar.u0 = false;
        nhb nhbVar = mhbVar.y0;
        nhbVar.d(false);
        nhbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
