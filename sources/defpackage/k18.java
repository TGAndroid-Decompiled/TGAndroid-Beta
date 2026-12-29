package defpackage;

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class k18 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final byte a;
    public final View b;

    public k18(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        xkb xkbVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                m18 m18Var = (m18) view;
                m18Var.g(m18Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                qlb qlbVar = (qlb) view;
                rlb rlbVar = qlbVar.i0;
                if (!qlbVar.e0 || (xkbVar = rlbVar.F0) == null || rlbVar.j0 != 0 || xkbVar.s || rlbVar.E0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = rlbVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                rlbVar.X1 = scaleFactor;
                rlbVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                rlbVar.F0.setZoom(rlbVar.X1);
                e5g e5gVar = rlbVar.Z0;
                if (e5gVar != null) {
                    e5gVar.b(false, rlbVar.X1);
                }
                rlbVar.j0(true);
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                qlb qlbVar = (qlb) this.b;
                rlb rlbVar = qlbVar.i0;
                if (rlbVar.F0 != null && rlbVar.j0 == 0 && !rlbVar.O0) {
                    qlbVar.e0 = true;
                    return super.onScaleBegin(scaleGestureDetector);
                }
                return false;
            default:
                return super.onScaleBegin(scaleGestureDetector);
        }
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                qlb qlbVar = (qlb) this.b;
                qlbVar.e0 = false;
                rlb rlbVar = qlbVar.i0;
                rlbVar.d(false);
                rlbVar.c();
                super.onScaleEnd(scaleGestureDetector);
                return;
            default:
                super.onScaleEnd(scaleGestureDetector);
                return;
        }
    }
}
