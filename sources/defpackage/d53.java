package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class d53 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final kr6 b;
    public final int c;
    public final int d;
    public final h53 e;

    public d53(h53 h53Var, kr6 kr6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = h53Var;
        this.b = kr6Var;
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
        kr6 kr6Var = this.b;
        h53 h53Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                h53Var.l(false);
                CropAreaView cropAreaView = h53Var.a;
                if (kr6Var != null) {
                    float f5 = kr6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        g53 g53Var = h53Var.N;
                        if (g53Var != null) {
                            g53Var.a0(true);
                        }
                    }
                    h53Var.setFreeform(kr6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = kr6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        f53 f53Var = h53Var.M;
                        f = f53Var.a;
                        f2 = f53Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        f53 f53Var2 = h53Var.M;
                        f = f53Var2.b;
                        f2 = f53Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (h53Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = h53Var.getCurrentWidth();
                        int currentHeight = h53Var.getCurrentHeight();
                        if ((i3 + h53Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, h53Var.y);
                    }
                    h53Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * kr6Var.e) / kr6Var.f);
                    f53 f53Var3 = h53Var.M;
                    f53Var3.j = kr6Var.l;
                    f53Var3.e(kr6Var.d);
                    f53 f53Var4 = h53Var.M;
                    float f6 = kr6Var.a * i;
                    float f7 = f53Var4.f;
                    f53Var4.g(f6 * f7, kr6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    f53 f53Var5 = h53Var.M;
                    f53Var5.f(kr6Var.c * (max / f53Var5.f), 0.0f, 0.0f);
                    h53Var.r(false);
                    g53 g53Var2 = h53Var.N;
                    if (g53Var2 != null) {
                        g53Var2.r0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                h53Var.l(false);
                CropAreaView cropAreaView2 = h53Var.a;
                if (kr6Var != null) {
                    float f8 = kr6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        g53 g53Var3 = h53Var.N;
                        if (g53Var3 != null) {
                            g53Var3.a0(true);
                        }
                    }
                    h53Var.setFreeform(kr6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = kr6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        f53 f53Var6 = h53Var.M;
                        f3 = f53Var6.a;
                        f4 = f53Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        f53 f53Var7 = h53Var.M;
                        f3 = f53Var7.b;
                        f4 = f53Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (h53Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = h53Var.getCurrentWidth();
                        int currentHeight2 = h53Var.getCurrentHeight();
                        if ((i4 + h53Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, h53Var.y);
                    }
                    h53Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * kr6Var.e) / kr6Var.f);
                    f53 f53Var8 = h53Var.M;
                    f53Var8.j = kr6Var.l;
                    f53Var8.e(kr6Var.d);
                    f53 f53Var9 = h53Var.M;
                    float f9 = kr6Var.a * i;
                    float f10 = f53Var9.f;
                    f53Var9.g(f9 * f10, kr6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    f53 f53Var10 = h53Var.M;
                    f53Var10.f(kr6Var.c * (max2 / f53Var10.f), 0.0f, 0.0f);
                    h53Var.r(false);
                    g53 g53Var4 = h53Var.N;
                    if (g53Var4 != null) {
                        g53Var4.r0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
