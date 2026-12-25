package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class su1 implements zt8, ol1 {
    public final wx1 a;

    public su1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final void D(boolean z) {
        de2 de2Var = this.a.Y;
        de2Var.e = !z;
        de2Var.invalidate();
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
    public final void Y(qh7 qh7Var) {
        wx1 wx1Var;
        Bitmap bitmap;
        if (qh7Var == null) {
            return;
        }
        if (MediaController.x().H(qh7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                wx1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (wx1Var.E0.getChildAt(i) instanceof dg2) {
                    dg2 dg2Var = (dg2) this.a.E0.getChildAt(i);
                    if (dg2Var.getMessageObject() != null && dg2Var.getMessageObject().i1() == qh7Var.i1()) {
                        ho l = dg2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                ru1 ru1Var = this.a.eb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                bu8 bu8Var = ru1Var.d;
                                if (bu8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = bu8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                rk4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            wx1Var.k6(true);
            MediaController x = MediaController.x();
            wx1 wx1Var2 = this.a;
            x.o0(wx1Var2.T8, wx1Var2.R8, wx1Var2.P8, true);
        }
        this.a.E0.invalidate();
    }

    @Override
    public final void t(qh7 qh7Var) {
        wx1 wx1Var = this.a;
        wx1Var.E0.P0(true);
        wx1Var.E0.I0();
        if (MediaController.x().H(qh7Var)) {
            wx1Var.q1.removeView(wx1Var.P8);
            wx1Var.P8 = null;
            wx1Var.T8 = null;
            wx1Var.R8 = null;
        }
        for (int i = 0; i < wx1Var.E0.getChildCount(); i++) {
            if (wx1Var.E0.getChildAt(i) instanceof dg2) {
                dg2 dg2Var = (dg2) wx1Var.E0.getChildAt(i);
                if (dg2Var.getMessageObject() != null && dg2Var.getMessageObject().i1() == qh7Var.i1()) {
                    dg2Var.getPhotoImage().u0(false, true);
                }
            }
        }
    }
}
