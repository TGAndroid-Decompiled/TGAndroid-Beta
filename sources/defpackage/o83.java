package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class o83 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public o83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        su4 su4Var = (su4) this.b;
        WindowManager.LayoutParams layoutParams = su4Var.g;
        int i = (int) (su4Var.i() * su4Var.D);
        layoutParams.width = i;
        su4Var.B = i;
        iv8 iv8Var = su4Var.b;
        int Y = iv8Var.Y();
        int p0 = iv8Var.p0();
        if (Y > 0 && p0 > 0) {
            f = p0 / Y;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (su4.j(f) * f)) * su4Var.D);
        layoutParams.height = j;
        su4Var.C = j;
        su4Var.v();
        su4Var.a.b.d();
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
                d93 d93Var = ((p83) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = d93Var.a;
                ImageView imageView = d93Var.b;
                if (d93Var.J) {
                    return true;
                }
                float f2 = d93Var.P.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!d93Var.r) {
                    i = cn.m;
                } else {
                    i = 0;
                }
                d93Var.P.f(scaleFactor, d93Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), d93Var.P.a() * (rl4.y((imageView.getHeight() - d93Var.H) - i, d93Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                d93Var.r(false);
                return true;
            default:
                su4 su4Var = (su4) obj;
                su4Var.D = qhf.a(scaleGestureDetector.getScaleFactor() * su4Var.D, 0.75f, su4Var.E);
                su4Var.B = (int) (su4Var.i() * su4Var.D);
                iv8 iv8Var = su4Var.b;
                int Y = iv8Var.Y();
                int p0 = iv8Var.p0();
                if (Y > 0 && p0 > 0) {
                    f = p0 / Y;
                } else {
                    f = 0.5625f;
                }
                su4Var.C = (int) (((int) (su4.j(f) * f)) * su4Var.D);
                cn.g3(new dp4(this, (byte) 8));
                if (scaleGestureDetector.getFocusX() >= cn.q.x / 2.0f) {
                    n = (i2 - su4Var.B) - su4.n();
                } else {
                    n = su4.n();
                }
                g9b g9bVar = su4Var.H;
                if (!g9bVar.f) {
                    g9bVar.b = su4Var.F;
                    g9bVar.c = true;
                    g9bVar.m.i = n;
                } else {
                    g9bVar.m.i = n;
                }
                g9bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = su4Var.C;
                float e = su4.e(focusY2 - (f3 / 2.0f), f3);
                g9b g9bVar2 = su4Var.I;
                if (!g9bVar2.f) {
                    g9bVar2.b = su4Var.G;
                    g9bVar2.c = true;
                    g9bVar2.m.i = e;
                } else {
                    g9bVar2.m.i = e;
                }
                g9bVar2.h();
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
                su4 su4Var = (su4) this.b;
                WindowManager.LayoutParams layoutParams = su4Var.g;
                iv8 iv8Var = su4Var.b;
                if (su4Var.v) {
                    su4Var.v = false;
                    su4Var.S = false;
                    iv8Var.W();
                    cn.r(su4Var.U);
                }
                su4Var.w = true;
                layoutParams.width = (int) (su4Var.i() * su4Var.E);
                int Y = iv8Var.Y();
                int p0 = iv8Var.p0();
                if (Y > 0 && p0 > 0) {
                    f = p0 / Y;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (su4.j(f) * f)) * su4Var.E);
                su4Var.v();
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
                su4 su4Var = (su4) this.b;
                up4 A = up4.A(su4Var.d);
                ((SharedPreferences) A.b).edit().putFloat("scale_factor", su4Var.D).apply();
                if (!su4Var.H.f && !su4Var.I.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ou4 ou4Var = new ou4(this, arrayList);
                g9b g9bVar = su4Var.H;
                if (!g9bVar.f) {
                    arrayList.add(g9bVar);
                } else {
                    g9bVar.a(ou4Var);
                }
                g9b g9bVar2 = su4Var.I;
                if (!g9bVar2.f) {
                    arrayList.add(g9bVar2);
                    return;
                } else {
                    g9bVar2.a(ou4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
