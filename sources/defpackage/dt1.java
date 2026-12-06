package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class dt1 implements uk8, sj1 {
    public final gw1 a;

    public dt1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void A(RectF rectF) {
        rectF.set(this.a.U.r.T.m);
    }

    @Override
    public final View H() {
        return this.a.U;
    }

    @Override
    public final void b(k97 k97Var) {
        gw1 gw1Var = this.a;
        gw1Var.A0.N0(true);
        gw1Var.A0.G0();
        if (MediaController.z().H(k97Var)) {
            gw1Var.m1.removeView(gw1Var.K8);
            gw1Var.K8 = null;
            gw1Var.N8 = null;
            gw1Var.M8 = null;
        }
        for (int i = 0; i < gw1Var.A0.getChildCount(); i++) {
            if (gw1Var.A0.getChildAt(i) instanceof qd2) {
                qd2 qd2Var = (qd2) gw1Var.A0.getChildAt(i);
                if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().f1() == k97Var.f1()) {
                    qd2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override
    public final TextureView k() {
        return this.a.N8;
    }

    @Override
    public final void m(k97 k97Var) {
        gw1 gw1Var;
        Bitmap bitmap;
        if (k97Var == null) {
            return;
        }
        if (MediaController.z().H(k97Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                gw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (gw1Var.A0.getChildAt(i) instanceof qd2) {
                    qd2 qd2Var = (qd2) this.a.A0.getChildAt(i);
                    if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().f1() == k97Var.f1()) {
                        ym m = qd2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                ct1 ct1Var = this.a.Va;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                wk8 wk8Var = ct1Var.d;
                                if (wk8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = wk8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                if4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            gw1Var.e6(true);
            MediaController z = MediaController.z();
            gw1 gw1Var2 = this.a;
            z.s0(gw1Var2.N8, gw1Var2.M8, gw1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void u(boolean z) {
        tb2 tb2Var = this.a.U;
        tb2Var.e = !z;
        tb2Var.invalidate();
    }
}
