package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class ks1 implements li8, zi1 {
    public final ov1 a;

    public ks1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final TextureView B() {
        return this.a.N8;
    }

    @Override
    public final void E(boolean z) {
        bb2 bb2Var = this.a.U;
        bb2Var.e = !z;
        bb2Var.invalidate();
    }

    @Override
    public final void G(RectF rectF) {
        rectF.set(this.a.U.r.S.m);
    }

    @Override
    public final View J() {
        return this.a.U;
    }

    @Override
    public final void c0(z77 z77Var) {
        ov1 ov1Var;
        Bitmap bitmap;
        if (z77Var == null) {
            return;
        }
        if (MediaController.z().H(z77Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                ov1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (ov1Var.A0.getChildAt(i) instanceof yc2) {
                    yc2 yc2Var = (yc2) this.a.A0.getChildAt(i);
                    if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() == z77Var.e1()) {
                        km m = yc2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                js1 js1Var = this.a.Va;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                ni8 ni8Var = js1Var.d;
                                if (ni8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = ni8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                zd4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            ov1Var.d6(true);
            MediaController z = MediaController.z();
            ov1 ov1Var2 = this.a;
            z.s0(ov1Var2.N8, ov1Var2.M8, ov1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void o(z77 z77Var) {
        ov1 ov1Var = this.a;
        ov1Var.A0.M0(true);
        ov1Var.A0.G0();
        if (MediaController.z().H(z77Var)) {
            ov1Var.m1.removeView(ov1Var.K8);
            ov1Var.K8 = null;
            ov1Var.N8 = null;
            ov1Var.M8 = null;
        }
        for (int i = 0; i < ov1Var.A0.getChildCount(); i++) {
            if (ov1Var.A0.getChildAt(i) instanceof yc2) {
                yc2 yc2Var = (yc2) ov1Var.A0.getChildAt(i);
                if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() == z77Var.e1()) {
                    yc2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }
}
