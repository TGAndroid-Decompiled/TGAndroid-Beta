package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class v53 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final tv6 b;
    public final int c;
    public final int d;
    public final z53 e;

    public v53(z53 z53Var, tv6 tv6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = z53Var;
        this.b = tv6Var;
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
        tv6 tv6Var = this.b;
        z53 z53Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                z53Var.l(false);
                CropAreaView cropAreaView = z53Var.a;
                if (tv6Var != null) {
                    float f5 = tv6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        y53 y53Var = z53Var.Q;
                        if (y53Var != null) {
                            y53Var.B0(true);
                        }
                    }
                    z53Var.setFreeform(tv6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = tv6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        x53 x53Var = z53Var.P;
                        f = x53Var.a;
                        f2 = x53Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        x53 x53Var2 = z53Var.P;
                        f = x53Var2.b;
                        f2 = x53Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (z53Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = z53Var.getCurrentWidth();
                        int currentHeight = z53Var.getCurrentHeight();
                        if ((i3 + z53Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, z53Var.y);
                    }
                    z53Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * tv6Var.e) / tv6Var.f);
                    x53 x53Var3 = z53Var.P;
                    x53Var3.j = tv6Var.l;
                    x53Var3.e(tv6Var.d);
                    x53 x53Var4 = z53Var.P;
                    float f6 = tv6Var.a * i;
                    float f7 = x53Var4.f;
                    x53Var4.g(f6 * f7, tv6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    x53 x53Var5 = z53Var.P;
                    x53Var5.f(tv6Var.c * (max / x53Var5.f), 0.0f, 0.0f);
                    z53Var.r(false);
                    y53 y53Var2 = z53Var.Q;
                    if (y53Var2 != null) {
                        y53Var2.Q0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                z53Var.l(false);
                CropAreaView cropAreaView2 = z53Var.a;
                if (tv6Var != null) {
                    float f8 = tv6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        y53 y53Var3 = z53Var.Q;
                        if (y53Var3 != null) {
                            y53Var3.B0(true);
                        }
                    }
                    z53Var.setFreeform(tv6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = tv6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        x53 x53Var6 = z53Var.P;
                        f3 = x53Var6.a;
                        f4 = x53Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        x53 x53Var7 = z53Var.P;
                        f3 = x53Var7.b;
                        f4 = x53Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (z53Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = z53Var.getCurrentWidth();
                        int currentHeight2 = z53Var.getCurrentHeight();
                        if ((i4 + z53Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, z53Var.y);
                    }
                    z53Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * tv6Var.e) / tv6Var.f);
                    x53 x53Var8 = z53Var.P;
                    x53Var8.j = tv6Var.l;
                    x53Var8.e(tv6Var.d);
                    x53 x53Var9 = z53Var.P;
                    float f9 = tv6Var.a * i;
                    float f10 = x53Var9.f;
                    x53Var9.g(f9 * f10, tv6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    x53 x53Var10 = z53Var.P;
                    x53Var10.f(tv6Var.c * (max2 / x53Var10.f), 0.0f, 0.0f);
                    z53Var.r(false);
                    y53 y53Var4 = z53Var.Q;
                    if (y53Var4 != null) {
                        y53Var4.Q0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
