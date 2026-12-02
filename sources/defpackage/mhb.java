package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class mhb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final nhb a;

    public mhb(nhb nhbVar) {
        this.a = nhbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        tgb tgbVar;
        nhb nhbVar = this.a;
        ohb ohbVar = nhbVar.y0;
        if (!nhbVar.u0 || (tgbVar = ohbVar.C0) == null || ohbVar.g0 != 0 || tgbVar.s || ohbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = ohbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        ohbVar.U1 = scaleFactor;
        ohbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        ohbVar.C0.setZoom(ohbVar.U1);
        jad jadVar = ohbVar.W0;
        if (jadVar != null) {
            jadVar.b(false, ohbVar.U1);
        }
        ohbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        nhb nhbVar = this.a;
        ohb ohbVar = nhbVar.y0;
        if (ohbVar.C0 != null && ohbVar.g0 == 0 && !ohbVar.L0) {
            nhbVar.u0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        nhb nhbVar = this.a;
        nhbVar.u0 = false;
        ohb ohbVar = nhbVar.y0;
        ohbVar.d(false);
        ohbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
