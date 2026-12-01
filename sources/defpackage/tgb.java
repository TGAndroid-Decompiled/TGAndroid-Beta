package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class tgb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final ugb a;

    public tgb(ugb ugbVar) {
        this.a = ugbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        agb agbVar;
        ugb ugbVar = this.a;
        vgb vgbVar = ugbVar.u0;
        if (!ugbVar.q0 || (agbVar = vgbVar.C0) == null || vgbVar.g0 != 0 || agbVar.s || vgbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = vgbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        vgbVar.U1 = scaleFactor;
        vgbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        vgbVar.C0.setZoom(vgbVar.U1);
        k9d k9dVar = vgbVar.W0;
        if (k9dVar != null) {
            k9dVar.b(false, vgbVar.U1);
        }
        vgbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        ugb ugbVar = this.a;
        vgb vgbVar = ugbVar.u0;
        if (vgbVar.C0 != null && vgbVar.g0 == 0 && !vgbVar.L0) {
            ugbVar.q0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        ugb ugbVar = this.a;
        ugbVar.q0 = false;
        vgb vgbVar = ugbVar.u0;
        vgbVar.d(false);
        vgbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
