package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class ekb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final fkb a;

    public ekb(fkb fkbVar) {
        this.a = fkbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        ljb ljbVar;
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        if (!fkbVar.a0 || (ljbVar = gkbVar.C0) == null || gkbVar.g0 != 0 || ljbVar.s || gkbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = gkbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        gkbVar.U1 = scaleFactor;
        gkbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        gkbVar.C0.setZoom(gkbVar.U1);
        wcd wcdVar = gkbVar.W0;
        if (wcdVar != null) {
            wcdVar.b(false, gkbVar.U1);
        }
        gkbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        if (gkbVar.C0 != null && gkbVar.g0 == 0 && !gkbVar.L0) {
            fkbVar.a0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        fkb fkbVar = this.a;
        fkbVar.a0 = false;
        gkb gkbVar = fkbVar.e0;
        gkbVar.d(false);
        gkbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
