package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class g63 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final zt6 b;
    public final int c;
    public final int d;
    public final k63 e;

    public g63(k63 k63Var, zt6 zt6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = k63Var;
        this.b = zt6Var;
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
        zt6 zt6Var = this.b;
        k63 k63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                k63Var.l(false);
                CropAreaView cropAreaView = k63Var.a;
                if (zt6Var != null) {
                    float f5 = zt6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        j63 j63Var = k63Var.N;
                        if (j63Var != null) {
                            j63Var.j0(true);
                        }
                    }
                    k63Var.setFreeform(zt6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = zt6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        i63 i63Var = k63Var.M;
                        f = i63Var.a;
                        f2 = i63Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        i63 i63Var2 = k63Var.M;
                        f = i63Var2.b;
                        f2 = i63Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (k63Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = k63Var.getCurrentWidth();
                        int currentHeight = k63Var.getCurrentHeight();
                        if ((i3 + k63Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, k63Var.y);
                    }
                    k63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * zt6Var.e) / zt6Var.f);
                    i63 i63Var3 = k63Var.M;
                    i63Var3.j = zt6Var.l;
                    i63Var3.e(zt6Var.d);
                    i63 i63Var4 = k63Var.M;
                    float f6 = zt6Var.a * i;
                    float f7 = i63Var4.f;
                    i63Var4.g(f6 * f7, zt6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    i63 i63Var5 = k63Var.M;
                    i63Var5.f(zt6Var.c * (max / i63Var5.f), 0.0f, 0.0f);
                    k63Var.r(false);
                    j63 j63Var2 = k63Var.N;
                    if (j63Var2 != null) {
                        j63Var2.z0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                k63Var.l(false);
                CropAreaView cropAreaView2 = k63Var.a;
                if (zt6Var != null) {
                    float f8 = zt6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        j63 j63Var3 = k63Var.N;
                        if (j63Var3 != null) {
                            j63Var3.j0(true);
                        }
                    }
                    k63Var.setFreeform(zt6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = zt6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        i63 i63Var6 = k63Var.M;
                        f3 = i63Var6.a;
                        f4 = i63Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        i63 i63Var7 = k63Var.M;
                        f3 = i63Var7.b;
                        f4 = i63Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (k63Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = k63Var.getCurrentWidth();
                        int currentHeight2 = k63Var.getCurrentHeight();
                        if ((i4 + k63Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, k63Var.y);
                    }
                    k63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * zt6Var.e) / zt6Var.f);
                    i63 i63Var8 = k63Var.M;
                    i63Var8.j = zt6Var.l;
                    i63Var8.e(zt6Var.d);
                    i63 i63Var9 = k63Var.M;
                    float f9 = zt6Var.a * i;
                    float f10 = i63Var9.f;
                    i63Var9.g(f9 * f10, zt6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    i63 i63Var10 = k63Var.M;
                    i63Var10.f(zt6Var.c * (max2 / i63Var10.f), 0.0f, 0.0f);
                    k63Var.r(false);
                    j63 j63Var4 = k63Var.N;
                    if (j63Var4 != null) {
                        j63Var4.z0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
