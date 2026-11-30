package defpackage;

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;
public final class heb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final ieb a;

    public heb(ieb iebVar) {
        this.a = iebVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        odb odbVar;
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        if (!iebVar.k0 || (odbVar = jebVar.C0) == null || jebVar.g0 != 0 || odbVar.s || jebVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = jebVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        jebVar.U1 = scaleFactor;
        jebVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        jebVar.C0.setZoom(jebVar.U1);
        o6d o6dVar = jebVar.W0;
        if (o6dVar != null) {
            o6dVar.b(false, jebVar.U1);
        }
        jebVar.j0(true);
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        if (jebVar.C0 != null && jebVar.g0 == 0 && !jebVar.L0) {
            iebVar.k0 = true;
            return super.onScaleBegin(scaleGestureDetector);
        }
        return false;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        ieb iebVar = this.a;
        iebVar.k0 = false;
        jeb jebVar = iebVar.o0;
        jebVar.d(false);
        jebVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
