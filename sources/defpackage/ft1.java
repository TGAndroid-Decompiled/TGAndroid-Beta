package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class ft1 implements rl8, uj1 {
    public final hw1 a;

    public ft1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override
    public final void B(ca7 ca7Var) {
        hw1 hw1Var;
        Bitmap bitmap;
        if (ca7Var == null) {
            return;
        }
        if (MediaController.y().I(ca7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                hw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (hw1Var.A0.getChildAt(i) instanceof td2) {
                    td2 td2Var = (td2) this.a.A0.getChildAt(i);
                    if (td2Var.getMessageObject() != null && td2Var.getMessageObject().f1() == ca7Var.f1()) {
                        en m = td2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                et1 et1Var = this.a.Za;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                tl8 tl8Var = et1Var.d;
                                if (tl8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = tl8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                lf4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            hw1Var.f6(true);
            MediaController y = MediaController.y();
            hw1 hw1Var2 = this.a;
            y.p0(hw1Var2.N8, hw1Var2.M8, hw1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final View C() {
        return this.a.U;
    }

    @Override
    public final void l(ca7 ca7Var) {
        hw1 hw1Var = this.a;
        hw1Var.A0.N0(true);
        hw1Var.A0.G0();
        if (MediaController.y().I(ca7Var)) {
            hw1Var.m1.removeView(hw1Var.K8);
            hw1Var.K8 = null;
            hw1Var.N8 = null;
            hw1Var.M8 = null;
        }
        for (int i = 0; i < hw1Var.A0.getChildCount(); i++) {
            if (hw1Var.A0.getChildAt(i) instanceof td2) {
                td2 td2Var = (td2) hw1Var.A0.getChildAt(i);
                if (td2Var.getMessageObject() != null && td2Var.getMessageObject().f1() == ca7Var.f1()) {
                    td2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override
    public final void u(boolean z) {
        wb2 wb2Var = this.a.U;
        wb2Var.e = !z;
        wb2Var.invalidate();
    }

    @Override
    public final TextureView v() {
        return this.a.N8;
    }

    @Override
    public final void x(RectF rectF) {
        rectF.set(this.a.U.r.T.m);
    }
}
