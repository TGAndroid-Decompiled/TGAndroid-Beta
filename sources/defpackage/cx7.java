package defpackage;

import android.view.ScaleGestureDetector;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class cx7 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final byte a;
    public final View b;

    public cx7(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        tdb tdbVar;
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ex7 ex7Var = (ex7) view;
                ex7Var.g(ex7Var.f + ((float) (Math.log(scaleGestureDetector.getScaleFactor()) / 0.6931471805599453d)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            default:
                meb mebVar = (meb) view;
                neb nebVar = mebVar.i0;
                if (!mebVar.e0 || (tdbVar = nebVar.F0) == null || nebVar.j0 != 0 || tdbVar.s || nebVar.E0.getFilledProgress() >= 1.0f) {
                    return false;
                }
                float scaleFactor = nebVar.X1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
                nebVar.X1 = scaleFactor;
                nebVar.X1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
                nebVar.F0.setZoom(nebVar.X1);
                ucg ucgVar = nebVar.Z0;
                if (ucgVar != null) {
                    ucgVar.b(false, nebVar.X1);
                }
                nebVar.j0(true);
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 1:
                meb mebVar = (meb) this.b;
                neb nebVar = mebVar.i0;
                if (nebVar.F0 != null && nebVar.j0 == 0 && !nebVar.O0) {
                    mebVar.e0 = true;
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
                meb mebVar = (meb) this.b;
                mebVar.e0 = false;
                neb nebVar = mebVar.i0;
                nebVar.d(false);
                nebVar.c();
                super.onScaleEnd(scaleGestureDetector);
                return;
            default:
                super.onScaleEnd(scaleGestureDetector);
                return;
        }
    }
}
