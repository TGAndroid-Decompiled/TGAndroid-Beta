package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class q83 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final l17 b;
    public final int c;
    public final int d;
    public final u83 e;

    public q83(u83 u83Var, l17 l17Var, int i, int i2, byte b) {
        this.a = b;
        this.e = u83Var;
        this.b = l17Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final boolean onPreDraw() {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        boolean z2;
        byte b = this.a;
        l17 l17Var = this.b;
        u83 u83Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                u83Var.l(false);
                CropAreaView cropAreaView = u83Var.a;
                if (l17Var != null) {
                    float f5 = l17Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        t83 t83Var = u83Var.Q;
                        if (t83Var != null) {
                            t83Var.Y(true);
                        }
                    }
                    u83Var.setFreeform(l17Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = l17Var.k;
                    if (i3 != 90 && i3 != 270) {
                        s83 s83Var = u83Var.P;
                        f = s83Var.a;
                        f2 = s83Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        s83 s83Var2 = u83Var.P;
                        f = s83Var2.b;
                        f2 = s83Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (u83Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = u83Var.getCurrentWidth();
                        int currentHeight = u83Var.getCurrentHeight();
                        if ((i3 + u83Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, u83Var.y);
                    }
                    u83Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * l17Var.e) / l17Var.f);
                    s83 s83Var3 = u83Var.P;
                    s83Var3.j = l17Var.l;
                    s83Var3.e(l17Var.d);
                    s83 s83Var4 = u83Var.P;
                    float f6 = l17Var.a * i;
                    float f7 = s83Var4.f;
                    s83Var4.g(f6 * f7, l17Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    s83 s83Var5 = u83Var.P;
                    s83Var5.f(l17Var.c * (max / s83Var5.f), 0.0f, 0.0f);
                    u83Var.r(false);
                    t83 t83Var2 = u83Var.Q;
                    if (t83Var2 != null) {
                        t83Var2.v0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                u83Var.l(false);
                CropAreaView cropAreaView2 = u83Var.a;
                if (l17Var != null) {
                    float f8 = l17Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        t83 t83Var3 = u83Var.Q;
                        if (t83Var3 != null) {
                            t83Var3.Y(true);
                        }
                    }
                    u83Var.setFreeform(l17Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = l17Var.k;
                    if (i4 != 90 && i4 != 270) {
                        s83 s83Var6 = u83Var.P;
                        f3 = s83Var6.a;
                        f4 = s83Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        s83 s83Var7 = u83Var.P;
                        f3 = s83Var7.b;
                        f4 = s83Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (u83Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = u83Var.getCurrentWidth();
                        int currentHeight2 = u83Var.getCurrentHeight();
                        if ((i4 + u83Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, u83Var.y);
                    }
                    u83Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * l17Var.e) / l17Var.f);
                    s83 s83Var8 = u83Var.P;
                    s83Var8.j = l17Var.l;
                    s83Var8.e(l17Var.d);
                    s83 s83Var9 = u83Var.P;
                    float f9 = l17Var.a * i;
                    float f10 = s83Var9.f;
                    s83Var9.g(f9 * f10, l17Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    s83 s83Var10 = u83Var.P;
                    s83Var10.f(l17Var.c * (max2 / s83Var10.f), 0.0f, 0.0f);
                    u83Var.r(false);
                    t83 t83Var4 = u83Var.Q;
                    if (t83Var4 != null) {
                        t83Var4.v0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
