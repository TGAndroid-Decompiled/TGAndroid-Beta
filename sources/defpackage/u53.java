package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class u53 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final nu6 b;
    public final int c;
    public final int d;
    public final y53 e;

    public u53(y53 y53Var, nu6 nu6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = y53Var;
        this.b = nu6Var;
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
        nu6 nu6Var = this.b;
        y53 y53Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                y53Var.l(false);
                CropAreaView cropAreaView = y53Var.a;
                if (nu6Var != null) {
                    float f5 = nu6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        x53 x53Var = y53Var.Q;
                        if (x53Var != null) {
                            x53Var.z0(true);
                        }
                    }
                    y53Var.setFreeform(nu6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = nu6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        w53 w53Var = y53Var.P;
                        f = w53Var.a;
                        f2 = w53Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        w53 w53Var2 = y53Var.P;
                        f = w53Var2.b;
                        f2 = w53Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (y53Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = y53Var.getCurrentWidth();
                        int currentHeight = y53Var.getCurrentHeight();
                        if ((i3 + y53Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, y53Var.y);
                    }
                    y53Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * nu6Var.e) / nu6Var.f);
                    w53 w53Var3 = y53Var.P;
                    w53Var3.j = nu6Var.l;
                    w53Var3.e(nu6Var.d);
                    w53 w53Var4 = y53Var.P;
                    float f6 = nu6Var.a * i;
                    float f7 = w53Var4.f;
                    w53Var4.g(f6 * f7, nu6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    w53 w53Var5 = y53Var.P;
                    w53Var5.f(nu6Var.c * (max / w53Var5.f), 0.0f, 0.0f);
                    y53Var.r(false);
                    x53 x53Var2 = y53Var.Q;
                    if (x53Var2 != null) {
                        x53Var2.Q0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                y53Var.l(false);
                CropAreaView cropAreaView2 = y53Var.a;
                if (nu6Var != null) {
                    float f8 = nu6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        x53 x53Var3 = y53Var.Q;
                        if (x53Var3 != null) {
                            x53Var3.z0(true);
                        }
                    }
                    y53Var.setFreeform(nu6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = nu6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        w53 w53Var6 = y53Var.P;
                        f3 = w53Var6.a;
                        f4 = w53Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        w53 w53Var7 = y53Var.P;
                        f3 = w53Var7.b;
                        f4 = w53Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (y53Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = y53Var.getCurrentWidth();
                        int currentHeight2 = y53Var.getCurrentHeight();
                        if ((i4 + y53Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, y53Var.y);
                    }
                    y53Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * nu6Var.e) / nu6Var.f);
                    w53 w53Var8 = y53Var.P;
                    w53Var8.j = nu6Var.l;
                    w53Var8.e(nu6Var.d);
                    w53 w53Var9 = y53Var.P;
                    float f9 = nu6Var.a * i;
                    float f10 = w53Var9.f;
                    w53Var9.g(f9 * f10, nu6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    w53 w53Var10 = y53Var.P;
                    w53Var10.f(nu6Var.c * (max2 / w53Var10.f), 0.0f, 0.0f);
                    y53Var.r(false);
                    x53 x53Var4 = y53Var.Q;
                    if (x53Var4 != null) {
                        x53Var4.Q0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
