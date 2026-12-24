package defpackage;

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class c18 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final byte a;
    public final View b;

    public c18(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        cnb cnbVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                e18 e18Var = (e18) view;
                e18Var.g(e18Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                wnb wnbVar = (wnb) view;
                xnb xnbVar = wnbVar.f0;
                if (!wnbVar.b0 || (cnbVar = xnbVar.C0) == null || xnbVar.g0 != 0 || cnbVar.s || xnbVar.B0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = xnbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                xnbVar.U1 = scaleFactor;
                xnbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                xnbVar.C0.setZoom(xnbVar.U1);
                eid eidVar = xnbVar.W0;
                if (eidVar != null) {
                    eidVar.b(false, xnbVar.U1);
                }
                xnbVar.j0(true);
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                wnb wnbVar = (wnb) this.b;
                xnb xnbVar = wnbVar.f0;
                if (xnbVar.C0 != null && xnbVar.g0 == 0 && !xnbVar.L0) {
                    wnbVar.b0 = true;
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
                wnb wnbVar = (wnb) this.b;
                wnbVar.b0 = false;
                xnb xnbVar = wnbVar.f0;
                xnbVar.d(false);
                xnbVar.c();
                super.onScaleEnd(scaleGestureDetector);
                return;
            default:
                super.onScaleEnd(scaleGestureDetector);
                return;
        }
    }
}
