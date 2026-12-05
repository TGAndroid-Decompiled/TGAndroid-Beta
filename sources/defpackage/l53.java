package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class l53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public l53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        zo4 zo4Var = (zo4) this.b;
        WindowManager.LayoutParams layoutParams = zo4Var.f;
        int i = (int) (zo4Var.i() * zo4Var.C);
        layoutParams.width = i;
        zo4Var.A = i;
        wk8 wk8Var = zo4Var.b;
        int Q = wk8Var.Q();
        int n0 = wk8Var.n0();
        if (Q > 0 && n0 > 0) {
            f = n0 / Q;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (zo4.j(f) * f)) * zo4Var.C);
        layoutParams.height = j;
        zo4Var.B = j;
        zo4Var.v();
        zo4Var.a.b.d();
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
                a63 a63Var = ((m53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = a63Var.a;
                ImageView imageView = a63Var.b;
                if (a63Var.G) {
                    return true;
                }
                float f2 = a63Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!a63Var.r) {
                    i = pl.m;
                } else {
                    i = 0;
                }
                a63Var.M.f(scaleFactor, a63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), a63Var.M.a() * (tg4.y((imageView.getHeight() - a63Var.E) - i, a63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                a63Var.r(false);
                return true;
            default:
                zo4 zo4Var = (zo4) obj;
                zo4Var.C = p1f.a(scaleGestureDetector.getScaleFactor() * zo4Var.C, 0.75f, zo4Var.D);
                zo4Var.A = (int) (zo4Var.i() * zo4Var.C);
                wk8 wk8Var = zo4Var.b;
                int Q = wk8Var.Q();
                int n0 = wk8Var.n0();
                if (Q > 0 && n0 > 0) {
                    f = n0 / Q;
                } else {
                    f = 0.5625f;
                }
                zo4Var.B = (int) (((int) (zo4.j(f) * f)) * zo4Var.C);
                pl.e3(new qk4(this, (byte) 4));
                if (scaleGestureDetector.getFocusX() >= pl.q.x / 2.0f) {
                    n = (i2 - zo4Var.A) - zo4.n();
                } else {
                    n = zo4.n();
                }
                axa axaVar = zo4Var.G;
                if (!axaVar.f) {
                    axaVar.b = zo4Var.E;
                    axaVar.c = true;
                    axaVar.m.i = n;
                } else {
                    axaVar.m.i = n;
                }
                axaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = zo4Var.B;
                float e = zo4.e(focusY2 - (f3 / 2.0f), f3);
                axa axaVar2 = zo4Var.H;
                if (!axaVar2.f) {
                    axaVar2.b = zo4Var.F;
                    axaVar2.c = true;
                    axaVar2.m.i = e;
                } else {
                    axaVar2.m.i = e;
                }
                axaVar2.h();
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
                zo4 zo4Var = (zo4) this.b;
                WindowManager.LayoutParams layoutParams = zo4Var.f;
                wk8 wk8Var = zo4Var.b;
                if (zo4Var.u) {
                    zo4Var.u = false;
                    zo4Var.R = false;
                    wk8Var.P();
                    pl.r(zo4Var.T);
                }
                zo4Var.v = true;
                layoutParams.width = (int) (zo4Var.i() * zo4Var.D);
                int Q = wk8Var.Q();
                int n0 = wk8Var.n0();
                if (Q > 0 && n0 > 0) {
                    f = n0 / Q;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (zo4.j(f) * f)) * zo4Var.D);
                zo4Var.v();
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
                zo4 zo4Var = (zo4) this.b;
                ap3 z = ap3.z(zo4Var.d);
                ((SharedPreferences) z.a).edit().putFloat("scale_factor", zo4Var.C).apply();
                if (!zo4Var.G.f && !zo4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                uo4 uo4Var = new uo4(this, arrayList);
                axa axaVar = zo4Var.G;
                if (!axaVar.f) {
                    arrayList.add(axaVar);
                } else {
                    axaVar.a(uo4Var);
                }
                axa axaVar2 = zo4Var.H;
                if (!axaVar2.f) {
                    arrayList.add(axaVar2);
                    return;
                } else {
                    axaVar2.a(uo4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
