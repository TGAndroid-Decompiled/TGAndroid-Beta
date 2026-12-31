package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class g43 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final wr6 b;
    public final int c;
    public final int d;
    public final k43 e;

    public g43(k43 k43Var, wr6 wr6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = k43Var;
        this.b = wr6Var;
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
        wr6 wr6Var = this.b;
        k43 k43Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                k43Var.l(false);
                CropAreaView cropAreaView = k43Var.a;
                if (wr6Var != null) {
                    float f5 = wr6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        j43 j43Var = k43Var.Q;
                        if (j43Var != null) {
                            j43Var.T0(true);
                        }
                    }
                    k43Var.setFreeform(wr6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = wr6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        i43 i43Var = k43Var.P;
                        f = i43Var.a;
                        f2 = i43Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        i43 i43Var2 = k43Var.P;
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
                        if ((i3 + k43Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, k43Var.y);
                    }
                    k43Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * wr6Var.e) / wr6Var.f);
                    i43 i43Var3 = k43Var.P;
                    i43Var3.j = wr6Var.l;
                    i43Var3.e(wr6Var.d);
                    i43 i43Var4 = k43Var.P;
                    float f6 = wr6Var.a * i;
                    float f7 = i43Var4.f;
                    i43Var4.g(f6 * f7, wr6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    i43 i43Var5 = k43Var.P;
                    i43Var5.f(wr6Var.c * (max / i43Var5.f), 0.0f, 0.0f);
                    k43Var.r(false);
                    j43 j43Var2 = k43Var.Q;
                    if (j43Var2 != null) {
                        j43Var2.S1(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                k43Var.l(false);
                CropAreaView cropAreaView2 = k43Var.a;
                if (wr6Var != null) {
                    float f8 = wr6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        j43 j43Var3 = k43Var.Q;
                        if (j43Var3 != null) {
                            j43Var3.T0(true);
                        }
                    }
                    k43Var.setFreeform(wr6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = wr6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        i43 i43Var6 = k43Var.P;
                        f3 = i43Var6.a;
                        f4 = i43Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        i43 i43Var7 = k43Var.P;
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
                        if ((i4 + k43Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, k43Var.y);
                    }
                    k43Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * wr6Var.e) / wr6Var.f);
                    i43 i43Var8 = k43Var.P;
                    i43Var8.j = wr6Var.l;
                    i43Var8.e(wr6Var.d);
                    i43 i43Var9 = k43Var.P;
                    float f9 = wr6Var.a * i;
                    float f10 = i43Var9.f;
                    i43Var9.g(f9 * f10, wr6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    i43 i43Var10 = k43Var.P;
                    i43Var10.f(wr6Var.c * (max2 / i43Var10.f), 0.0f, 0.0f);
                    k43Var.r(false);
                    j43 j43Var4 = k43Var.Q;
                    if (j43Var4 != null) {
                        j43Var4.S1(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
