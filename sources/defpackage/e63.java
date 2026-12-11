package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class e63 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final nt6 b;
    public final int c;
    public final int d;
    public final i63 e;

    public e63(i63 i63Var, nt6 nt6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = i63Var;
        this.b = nt6Var;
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
        nt6 nt6Var = this.b;
        i63 i63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                i63Var.l(false);
                CropAreaView cropAreaView = i63Var.a;
                if (nt6Var != null) {
                    float f5 = nt6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        h63 h63Var = i63Var.N;
                        if (h63Var != null) {
                            h63Var.i0(true);
                        }
                    }
                    i63Var.setFreeform(nt6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = nt6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        g63 g63Var = i63Var.M;
                        f = g63Var.a;
                        f2 = g63Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        g63 g63Var2 = i63Var.M;
                        f = g63Var2.b;
                        f2 = g63Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (i63Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = i63Var.getCurrentWidth();
                        int currentHeight = i63Var.getCurrentHeight();
                        if ((i3 + i63Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, i63Var.y);
                    }
                    i63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * nt6Var.e) / nt6Var.f);
                    g63 g63Var3 = i63Var.M;
                    g63Var3.j = nt6Var.l;
                    g63Var3.e(nt6Var.d);
                    g63 g63Var4 = i63Var.M;
                    float f6 = nt6Var.a * i;
                    float f7 = g63Var4.f;
                    g63Var4.g(f6 * f7, nt6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    g63 g63Var5 = i63Var.M;
                    g63Var5.f(nt6Var.c * (max / g63Var5.f), 0.0f, 0.0f);
                    i63Var.r(false);
                    h63 h63Var2 = i63Var.N;
                    if (h63Var2 != null) {
                        h63Var2.z0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                i63Var.l(false);
                CropAreaView cropAreaView2 = i63Var.a;
                if (nt6Var != null) {
                    float f8 = nt6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        h63 h63Var3 = i63Var.N;
                        if (h63Var3 != null) {
                            h63Var3.i0(true);
                        }
                    }
                    i63Var.setFreeform(nt6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = nt6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        g63 g63Var6 = i63Var.M;
                        f3 = g63Var6.a;
                        f4 = g63Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        g63 g63Var7 = i63Var.M;
                        f3 = g63Var7.b;
                        f4 = g63Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (i63Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = i63Var.getCurrentWidth();
                        int currentHeight2 = i63Var.getCurrentHeight();
                        if ((i4 + i63Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, i63Var.y);
                    }
                    i63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * nt6Var.e) / nt6Var.f);
                    g63 g63Var8 = i63Var.M;
                    g63Var8.j = nt6Var.l;
                    g63Var8.e(nt6Var.d);
                    g63 g63Var9 = i63Var.M;
                    float f9 = nt6Var.a * i;
                    float f10 = g63Var9.f;
                    g63Var9.g(f9 * f10, nt6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    g63 g63Var10 = i63Var.M;
                    g63Var10.f(nt6Var.c * (max2 / g63Var10.f), 0.0f, 0.0f);
                    i63Var.r(false);
                    h63 h63Var4 = i63Var.N;
                    if (h63Var4 != null) {
                        h63Var4.z0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
