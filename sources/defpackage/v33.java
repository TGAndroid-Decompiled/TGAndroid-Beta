package defpackage;

import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class v33 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public v33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        do4 do4Var = (do4) this.b;
        WindowManager.LayoutParams layoutParams = do4Var.g;
        int i = (int) (do4Var.i() * do4Var.D);
        layoutParams.width = i;
        do4Var.B = i;
        sj8 sj8Var = do4Var.b;
        int X = sj8Var.X();
        int m0 = sj8Var.m0();
        if (X > 0 && m0 > 0) {
            f = m0 / X;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (do4.j(f) * f)) * do4Var.D);
        layoutParams.height = j;
        do4Var.C = j;
        do4Var.v();
        do4Var.a.b.d();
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
                k43 k43Var = ((w33) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = k43Var.a;
                ImageView imageView = k43Var.b;
                if (k43Var.J) {
                    return true;
                }
                float f2 = k43Var.P.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!k43Var.r) {
                    i = pm.m;
                } else {
                    i = 0;
                }
                k43Var.P.f(scaleFactor, k43Var.P.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), k43Var.P.a() * (of4.z((imageView.getHeight() - k43Var.H) - i, k43Var.I, 2.0f, focusY) / cropAreaView.getCropHeight()));
                k43Var.r(false);
                return true;
            default:
                do4 do4Var = (do4) obj;
                do4Var.D = o3i.a(scaleGestureDetector.getScaleFactor() * do4Var.D, 0.75f, do4Var.E);
                do4Var.B = (int) (do4Var.i() * do4Var.D);
                sj8 sj8Var = do4Var.b;
                int X = sj8Var.X();
                int m0 = sj8Var.m0();
                if (X > 0 && m0 > 0) {
                    f = m0 / X;
                } else {
                    f = 0.5625f;
                }
                do4Var.C = (int) (((int) (do4.j(f) * f)) * do4Var.D);
                pm.h3(new lj4(this, (byte) 6));
                if (scaleGestureDetector.getFocusX() >= pm.q.x / 2.0f) {
                    n = (i2 - do4Var.B) - do4.n();
                } else {
                    n = do4.n();
                }
                ata ataVar = do4Var.H;
                if (!ataVar.f) {
                    ataVar.b = do4Var.F;
                    ataVar.c = true;
                    ataVar.m.i = n;
                } else {
                    ataVar.m.i = n;
                }
                ataVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = do4Var.C;
                float e = do4.e(focusY2 - (f3 / 2.0f), f3);
                ata ataVar2 = do4Var.I;
                if (!ataVar2.f) {
                    ataVar2.b = do4Var.G;
                    ataVar2.c = true;
                    ataVar2.m.i = e;
                } else {
                    ataVar2.m.i = e;
                }
                ataVar2.h();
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
                do4 do4Var = (do4) this.b;
                WindowManager.LayoutParams layoutParams = do4Var.g;
                sj8 sj8Var = do4Var.b;
                if (do4Var.v) {
                    do4Var.v = false;
                    do4Var.S = false;
                    sj8Var.U();
                    pm.r(do4Var.U);
                }
                do4Var.w = true;
                layoutParams.width = (int) (do4Var.i() * do4Var.E);
                int X = sj8Var.X();
                int m0 = sj8Var.m0();
                if (X > 0 && m0 > 0) {
                    f = m0 / X;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (do4.j(f) * f)) * do4Var.E);
                do4Var.v();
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
                do4 do4Var = (do4) this.b;
                ao4 c = ao4.c(do4Var.d);
                c.a.edit().putFloat("scale_factor", do4Var.D).apply();
                if (!do4Var.H.f && !do4Var.I.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                yn4 yn4Var = new yn4(this, arrayList);
                ata ataVar = do4Var.H;
                if (!ataVar.f) {
                    arrayList.add(ataVar);
                } else {
                    ataVar.a(yn4Var);
                }
                ata ataVar2 = do4Var.I;
                if (!ataVar2.f) {
                    arrayList.add(ataVar2);
                    return;
                } else {
                    ataVar2.a(yn4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
