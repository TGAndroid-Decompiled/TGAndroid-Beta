package defpackage;

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class k53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public k53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        pq4 pq4Var = (pq4) this.b;
        WindowManager.LayoutParams layoutParams = pq4Var.g;
        int i = (int) (pq4Var.i() * pq4Var.D);
        layoutParams.width = i;
        pq4Var.B = i;
        mo8 mo8Var = pq4Var.b;
        int L = mo8Var.L();
        int a0 = mo8Var.a0();
        if (L > 0 && a0 > 0) {
            f = a0 / L;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (pq4.j(f) * f)) * pq4Var.D);
        layoutParams.height = j;
        pq4Var.C = j;
        pq4Var.v();
        pq4Var.a.b.d();
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        int i;
        float f;
        int i2;
        float n;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                z53 z53Var = ((l53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = z53Var.a;
                ImageView imageView = z53Var.b;
                if (z53Var.J) {
                    return true;
                }
                float f2 = z53Var.P.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!z53Var.r) {
                    i = nm.m;
                } else {
                    i = 0;
                }
                z53Var.P.f(scaleFactor, z53Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), z53Var.P.a() * (sh4.y((imageView.getHeight() - z53Var.H) - i, z53Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                z53Var.r(false);
                return true;
            default:
                pq4 pq4Var = (pq4) obj;
                pq4Var.D = mvh.a(scaleGestureDetector.getScaleFactor() * pq4Var.D, 0.75f, pq4Var.E);
                pq4Var.B = (int) (pq4Var.i() * pq4Var.D);
                mo8 mo8Var = pq4Var.b;
                int L = mo8Var.L();
                int a0 = mo8Var.a0();
                if (L > 0 && a0 > 0) {
                    f = a0 / L;
                } else {
                    f = 0.5625f;
                }
                pq4Var.C = (int) (((int) (pq4.j(f) * f)) * pq4Var.D);
                nm.h3(new al4(this, (byte) 9));
                if (scaleGestureDetector.getFocusX() >= nm.q.x / 2.0f) {
                    n = (i2 - pq4Var.B) - pq4.n();
                } else {
                    n = pq4.n();
                }
                sza szaVar = pq4Var.H;
                if (!szaVar.f) {
                    szaVar.b = pq4Var.F;
                    szaVar.c = true;
                    szaVar.m.i = n;
                } else {
                    szaVar.m.i = n;
                }
                szaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = pq4Var.C;
                float e = pq4.e(focusY2 - (f3 / 2.0f), f3);
                sza szaVar2 = pq4Var.I;
                if (!szaVar2.f) {
                    szaVar2.b = pq4Var.G;
                    szaVar2.c = true;
                    szaVar2.m.i = e;
                } else {
                    szaVar2.m.i = e;
                }
                szaVar2.h();
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        float f;
        switch (this.a) {
            case 0:
                break;
            default:
                pq4 pq4Var = (pq4) this.b;
                WindowManager.LayoutParams layoutParams = pq4Var.g;
                mo8 mo8Var = pq4Var.b;
                if (pq4Var.v) {
                    pq4Var.v = false;
                    pq4Var.S = false;
                    mo8Var.K();
                    nm.r(pq4Var.U);
                }
                pq4Var.w = true;
                layoutParams.width = (int) (pq4Var.i() * pq4Var.E);
                int L = mo8Var.L();
                int a0 = mo8Var.a0();
                if (L > 0 && a0 > 0) {
                    f = a0 / L;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (pq4.j(f) * f)) * pq4Var.E);
                pq4Var.v();
                break;
        }
        return true;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                return;
            default:
                pq4 pq4Var = (pq4) this.b;
                mq4 c = mq4.c(pq4Var.d);
                c.a.edit().putFloat("scale_factor", pq4Var.D).apply();
                if (!pq4Var.H.f && !pq4Var.I.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                kq4 kq4Var = new kq4(this, arrayList);
                sza szaVar = pq4Var.H;
                if (!szaVar.f) {
                    arrayList.add(szaVar);
                } else {
                    szaVar.a(kq4Var);
                }
                sza szaVar2 = pq4Var.I;
                if (!szaVar2.f) {
                    arrayList.add(szaVar2);
                    return;
                } else {
                    szaVar2.a(kq4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
