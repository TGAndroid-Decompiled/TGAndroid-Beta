package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class it1 implements bm8, xj1 {
    public final kw1 a;

    public it1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void b(pa7 pa7Var) {
        kw1 kw1Var = this.a;
        kw1Var.A0.N0(true);
        kw1Var.A0.G0();
        if (MediaController.z().H(pa7Var)) {
            kw1Var.m1.removeView(kw1Var.K8);
            kw1Var.K8 = null;
            kw1Var.N8 = null;
            kw1Var.M8 = null;
        }
        for (int i = 0; i < kw1Var.A0.getChildCount(); i++) {
            if (kw1Var.A0.getChildAt(i) instanceof vd2) {
                vd2 vd2Var = (vd2) kw1Var.A0.getChildAt(i);
                if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().f1() == pa7Var.f1()) {
                    vd2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override
    public final TextureView j() {
        return this.a.N8;
    }

    @Override
    public final void l(pa7 pa7Var) {
        kw1 kw1Var;
        Bitmap bitmap;
        if (pa7Var == null) {
            return;
        }
        if (MediaController.z().H(pa7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                kw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (kw1Var.A0.getChildAt(i) instanceof vd2) {
                    vd2 vd2Var = (vd2) this.a.A0.getChildAt(i);
                    if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().f1() == pa7Var.f1()) {
                        fn m = vd2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                ht1 ht1Var = this.a.Va;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                dm8 dm8Var = ht1Var.d;
                                if (dm8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = dm8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                mf4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            kw1Var.e6(true);
            MediaController z = MediaController.z();
            kw1 kw1Var2 = this.a;
            z.s0(kw1Var2.N8, kw1Var2.M8, kw1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void u(boolean z) {
        yb2 yb2Var = this.a.U;
        yb2Var.e = !z;
        yb2Var.invalidate();
    }

    @Override
    public final void v(RectF rectF) {
        rectF.set(this.a.U.r.T.m);
    }

    @Override
    public final View z() {
        return this.a.U;
    }
}
