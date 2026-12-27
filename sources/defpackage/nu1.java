package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class nu1 implements vu8, kl1 {
    public final rx1 a;

    public nu1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final View B0() {
        return this.a.Y;
    }

    @Override
    public final void M(vh7 vh7Var) {
        rx1 rx1Var;
        Bitmap bitmap;
        if (vh7Var == null) {
            return;
        }
        if (MediaController.x().H(vh7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                rx1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (rx1Var.E0.getChildAt(i) instanceof wf2) {
                    wf2 wf2Var = (wf2) this.a.E0.getChildAt(i);
                    if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() == vh7Var.i1()) {
                        fo l = wf2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                mu1 mu1Var = this.a.fb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                xu8 xu8Var = mu1Var.d;
                                if (xu8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = xu8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                mk4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            rx1Var.l6(true);
            MediaController x = MediaController.x();
            rx1 rx1Var2 = this.a;
            x.o0(rx1Var2.U8, rx1Var2.S8, rx1Var2.Q8, true);
        }
        this.a.E0.invalidate();
    }

    @Override
    public final void d0(boolean z) {
        wd2 wd2Var = this.a.Y;
        wd2Var.e = !z;
        wd2Var.invalidate();
    }

    @Override
    public final void g0(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override
    public final void k(vh7 vh7Var) {
        rx1 rx1Var = this.a;
        rx1Var.E0.P0(true);
        rx1Var.E0.I0();
        if (MediaController.x().H(vh7Var)) {
            rx1Var.q1.removeView(rx1Var.Q8);
            rx1Var.Q8 = null;
            rx1Var.U8 = null;
            rx1Var.S8 = null;
        }
        for (int i = 0; i < rx1Var.E0.getChildCount(); i++) {
            if (rx1Var.E0.getChildAt(i) instanceof wf2) {
                wf2 wf2Var = (wf2) rx1Var.E0.getChildAt(i);
                if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() == vh7Var.i1()) {
                    wf2Var.getPhotoImage().u0(false, true);
                }
            }
        }
    }

    @Override
    public final TextureView z() {
        return this.a.U8;
    }
}
