package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class slb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final tlb a;

    public slb(tlb tlbVar) {
        this.a = tlbVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        zkb zkbVar;
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        if (!tlbVar.b0 || (zkbVar = ulbVar.C0) == null || ulbVar.g0 != 0 || zkbVar.s || ulbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = ulbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        ulbVar.U1 = scaleFactor;
        ulbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        ulbVar.C0.setZoom(ulbVar.U1);
        qed qedVar = ulbVar.W0;
        if (qedVar != null) {
            qedVar.b(false, ulbVar.U1);
        }
        ulbVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        if (ulbVar.C0 != null && ulbVar.g0 == 0 && !ulbVar.L0) {
            tlbVar.b0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        tlb tlbVar = this.a;
        tlbVar.b0 = false;
        ulb ulbVar = tlbVar.f0;
        ulbVar.d(false);
        ulbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
