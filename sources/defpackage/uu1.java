package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class uu1 implements zu8, ql1 {
    public final yx1 a;

    public uu1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final void D(boolean z) {
        ee2 ee2Var = this.a.Y;
        ee2Var.e = !z;
        ee2Var.invalidate();
    }

    @Override
    public final void H(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override
    public final TextureView J() {
        return this.a.T8;
    }

    @Override
    public final View O() {
        return this.a.Y;
    }

    @Override
    public final void Z(fi7 fi7Var) {
        yx1 yx1Var;
        Bitmap bitmap;
        if (fi7Var == null) {
            return;
        }
        if (MediaController.x().H(fi7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                yx1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (yx1Var.E0.getChildAt(i) instanceof eg2) {
                    eg2 eg2Var = (eg2) this.a.E0.getChildAt(i);
                    if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().i1() == fi7Var.i1()) {
                        ho l = eg2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                tu1 tu1Var = this.a.eb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                bv8 bv8Var = tu1Var.d;
                                if (bv8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = bv8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                tk4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            yx1Var.k6(true);
            MediaController x = MediaController.x();
            yx1 yx1Var2 = this.a;
            x.o0(yx1Var2.T8, yx1Var2.R8, yx1Var2.P8, true);
        }
        this.a.E0.invalidate();
    }

    @Override
    public final void t(fi7 fi7Var) {
        yx1 yx1Var = this.a;
        yx1Var.E0.P0(true);
        yx1Var.E0.I0();
        if (MediaController.x().H(fi7Var)) {
            yx1Var.q1.removeView(yx1Var.P8);
            yx1Var.P8 = null;
            yx1Var.T8 = null;
            yx1Var.R8 = null;
        }
        for (int i = 0; i < yx1Var.E0.getChildCount(); i++) {
            if (yx1Var.E0.getChildAt(i) instanceof eg2) {
                eg2 eg2Var = (eg2) yx1Var.E0.getChildAt(i);
                if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().i1() == fi7Var.i1()) {
                    eg2Var.getPhotoImage().u0(false, true);
                }
            }
        }
    }
}
