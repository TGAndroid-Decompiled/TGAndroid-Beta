package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class ijb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final jjb a;

    public ijb(jjb jjbVar) {
        this.a = jjbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        pib pibVar;
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        if (!jjbVar.a0 || (pibVar = kjbVar.C0) == null || kjbVar.g0 != 0 || pibVar.s || kjbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = kjbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        kjbVar.U1 = scaleFactor;
        kjbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        kjbVar.C0.setZoom(kjbVar.U1);
        dcd dcdVar = kjbVar.W0;
        if (dcdVar != null) {
            dcdVar.b(false, kjbVar.U1);
        }
        kjbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        if (kjbVar.C0 != null && kjbVar.g0 == 0 && !kjbVar.L0) {
            jjbVar.a0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        jjb jjbVar = this.a;
        jjbVar.a0 = false;
        kjb kjbVar = jjbVar.e0;
        kjbVar.d(false);
        kjbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
