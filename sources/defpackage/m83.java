package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class m83 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public m83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        qu4 qu4Var = (qu4) this.b;
        WindowManager.LayoutParams layoutParams = qu4Var.g;
        int i = (int) (qu4Var.i() * qu4Var.D);
        layoutParams.width = i;
        qu4Var.B = i;
        iu8 iu8Var = qu4Var.b;
        int Y = iu8Var.Y();
        int q0 = iu8Var.q0();
        if (Y > 0 && q0 > 0) {
            f = q0 / Y;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (qu4.j(f) * f)) * qu4Var.D);
        layoutParams.height = j;
        qu4Var.C = j;
        qu4Var.v();
        qu4Var.a.b.d();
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
                b93 b93Var = ((n83) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = b93Var.a;
                ImageView imageView = b93Var.b;
                if (b93Var.J) {
                    return true;
                }
                float f2 = b93Var.P.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!b93Var.r) {
                    i = cn.m;
                } else {
                    i = 0;
                }
                b93Var.P.f(scaleFactor, b93Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), b93Var.P.a() * (pl4.y((imageView.getHeight() - b93Var.H) - i, b93Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                b93Var.r(false);
                return true;
            default:
                qu4 qu4Var = (qu4) obj;
                qu4Var.D = igf.a(scaleGestureDetector.getScaleFactor() * qu4Var.D, 0.75f, qu4Var.E);
                qu4Var.B = (int) (qu4Var.i() * qu4Var.D);
                iu8 iu8Var = qu4Var.b;
                int Y = iu8Var.Y();
                int q0 = iu8Var.q0();
                if (Y > 0 && q0 > 0) {
                    f = q0 / Y;
                } else {
                    f = 0.5625f;
                }
                qu4Var.C = (int) (((int) (qu4.j(f) * f)) * qu4Var.D);
                cn.g3(new yo4(this, (byte) 9));
                if (scaleGestureDetector.getFocusX() >= cn.q.x / 2.0f) {
                    n = (i2 - qu4Var.B) - qu4.n();
                } else {
                    n = qu4.n();
                }
                h8b h8bVar = qu4Var.H;
                if (!h8bVar.f) {
                    h8bVar.b = qu4Var.F;
                    h8bVar.c = true;
                    h8bVar.m.i = n;
                } else {
                    h8bVar.m.i = n;
                }
                h8bVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = qu4Var.C;
                float e = qu4.e(focusY2 - (f3 / 2.0f), f3);
                h8b h8bVar2 = qu4Var.I;
                if (!h8bVar2.f) {
                    h8bVar2.b = qu4Var.G;
                    h8bVar2.c = true;
                    h8bVar2.m.i = e;
                } else {
                    h8bVar2.m.i = e;
                }
                h8bVar2.h();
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
                qu4 qu4Var = (qu4) this.b;
                WindowManager.LayoutParams layoutParams = qu4Var.g;
                iu8 iu8Var = qu4Var.b;
                if (qu4Var.v) {
                    qu4Var.v = false;
                    qu4Var.S = false;
                    iu8Var.W();
                    cn.r(qu4Var.U);
                }
                qu4Var.w = true;
                layoutParams.width = (int) (qu4Var.i() * qu4Var.E);
                int Y = iu8Var.Y();
                int q0 = iu8Var.q0();
                if (Y > 0 && q0 > 0) {
                    f = q0 / Y;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (qu4.j(f) * f)) * qu4Var.E);
                qu4Var.v();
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
                qu4 qu4Var = (qu4) this.b;
                sp4 A = sp4.A(qu4Var.d);
                ((SharedPreferences) A.b).edit().putFloat("scale_factor", qu4Var.D).apply();
                if (!qu4Var.H.f && !qu4Var.I.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                mu4 mu4Var = new mu4(this, arrayList);
                h8b h8bVar = qu4Var.H;
                if (!h8bVar.f) {
                    arrayList.add(h8bVar);
                } else {
                    h8bVar.a(mu4Var);
                }
                h8b h8bVar2 = qu4Var.I;
                if (!h8bVar2.f) {
                    arrayList.add(h8bVar2);
                    return;
                } else {
                    h8bVar2.a(mu4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
