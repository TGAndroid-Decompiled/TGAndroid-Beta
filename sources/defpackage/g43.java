package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class g43 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final jp6 b;
    public final int c;
    public final int d;
    public final k43 e;

    public g43(k43 k43Var, jp6 jp6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = k43Var;
        this.b = jp6Var;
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
        jp6 jp6Var = this.b;
        k43 k43Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                k43Var.l(false);
                CropAreaView cropAreaView = k43Var.a;
                if (jp6Var != null) {
                    float f5 = jp6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        j43 j43Var = k43Var.N;
                        if (j43Var != null) {
                            j43Var.t0(true);
                        }
                    }
                    k43Var.setFreeform(jp6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = jp6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        i43 i43Var = k43Var.M;
                        f = i43Var.a;
                        f2 = i43Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        i43 i43Var2 = k43Var.M;
                        f = i43Var2.b;
                        f2 = i43Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (k43Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = k43Var.getCurrentWidth();
                        int currentHeight = k43Var.getCurrentHeight();
                        if ((i3 + k43Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, k43Var.y);
                    }
                    k43Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * jp6Var.e) / jp6Var.f);
                    i43 i43Var3 = k43Var.M;
                    i43Var3.j = jp6Var.l;
                    i43Var3.e(jp6Var.d);
                    i43 i43Var4 = k43Var.M;
                    float f6 = jp6Var.a * i;
                    float f7 = i43Var4.f;
                    i43Var4.g(f6 * f7, jp6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    i43 i43Var5 = k43Var.M;
                    i43Var5.f(jp6Var.c * (max / i43Var5.f), 0.0f, 0.0f);
                    k43Var.r(false);
                    j43 j43Var2 = k43Var.N;
                    if (j43Var2 != null) {
                        j43Var2.F0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                k43Var.l(false);
                CropAreaView cropAreaView2 = k43Var.a;
                if (jp6Var != null) {
                    float f8 = jp6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        j43 j43Var3 = k43Var.N;
                        if (j43Var3 != null) {
                            j43Var3.t0(true);
                        }
                    }
                    k43Var.setFreeform(jp6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = jp6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        i43 i43Var6 = k43Var.M;
                        f3 = i43Var6.a;
                        f4 = i43Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        i43 i43Var7 = k43Var.M;
                        f3 = i43Var7.b;
                        f4 = i43Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (k43Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = k43Var.getCurrentWidth();
                        int currentHeight2 = k43Var.getCurrentHeight();
                        if ((i4 + k43Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, k43Var.y);
                    }
                    k43Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * jp6Var.e) / jp6Var.f);
                    i43 i43Var8 = k43Var.M;
                    i43Var8.j = jp6Var.l;
                    i43Var8.e(jp6Var.d);
                    i43 i43Var9 = k43Var.M;
                    float f9 = jp6Var.a * i;
                    float f10 = i43Var9.f;
                    i43Var9.g(f9 * f10, jp6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    i43 i43Var10 = k43Var.M;
                    i43Var10.f(jp6Var.c * (max2 / i43Var10.f), 0.0f, 0.0f);
                    k43Var.r(false);
                    j43 j43Var4 = k43Var.N;
                    if (j43Var4 != null) {
                        j43Var4.F0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
