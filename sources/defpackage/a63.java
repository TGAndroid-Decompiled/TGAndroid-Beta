package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class a63 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final us6 b;
    public final int c;
    public final int d;
    public final e63 e;

    public a63(e63 e63Var, us6 us6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = e63Var;
        this.b = us6Var;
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
        us6 us6Var = this.b;
        e63 e63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                e63Var.l(false);
                CropAreaView cropAreaView = e63Var.a;
                if (us6Var != null) {
                    float f5 = us6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        d63 d63Var = e63Var.N;
                        if (d63Var != null) {
                            d63Var.j0(true);
                        }
                    }
                    e63Var.setFreeform(us6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = us6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        c63 c63Var = e63Var.M;
                        f = c63Var.a;
                        f2 = c63Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        c63 c63Var2 = e63Var.M;
                        f = c63Var2.b;
                        f2 = c63Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (e63Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = e63Var.getCurrentWidth();
                        int currentHeight = e63Var.getCurrentHeight();
                        if ((i3 + e63Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, e63Var.y);
                    }
                    e63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * us6Var.e) / us6Var.f);
                    c63 c63Var3 = e63Var.M;
                    c63Var3.j = us6Var.l;
                    c63Var3.e(us6Var.d);
                    c63 c63Var4 = e63Var.M;
                    float f6 = us6Var.a * i;
                    float f7 = c63Var4.f;
                    c63Var4.g(f6 * f7, us6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    c63 c63Var5 = e63Var.M;
                    c63Var5.f(us6Var.c * (max / c63Var5.f), 0.0f, 0.0f);
                    e63Var.r(false);
                    d63 d63Var2 = e63Var.N;
                    if (d63Var2 != null) {
                        d63Var2.z0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                e63Var.l(false);
                CropAreaView cropAreaView2 = e63Var.a;
                if (us6Var != null) {
                    float f8 = us6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        d63 d63Var3 = e63Var.N;
                        if (d63Var3 != null) {
                            d63Var3.j0(true);
                        }
                    }
                    e63Var.setFreeform(us6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = us6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        c63 c63Var6 = e63Var.M;
                        f3 = c63Var6.a;
                        f4 = c63Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        c63 c63Var7 = e63Var.M;
                        f3 = c63Var7.b;
                        f4 = c63Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (e63Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = e63Var.getCurrentWidth();
                        int currentHeight2 = e63Var.getCurrentHeight();
                        if ((i4 + e63Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, e63Var.y);
                    }
                    e63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * us6Var.e) / us6Var.f);
                    c63 c63Var8 = e63Var.M;
                    c63Var8.j = us6Var.l;
                    c63Var8.e(us6Var.d);
                    c63 c63Var9 = e63Var.M;
                    float f9 = us6Var.a * i;
                    float f10 = c63Var9.f;
                    c63Var9.g(f9 * f10, us6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    c63 c63Var10 = e63Var.M;
                    c63Var10.f(us6Var.c * (max2 / c63Var10.f), 0.0f, 0.0f);
                    e63Var.r(false);
                    d63 d63Var4 = e63Var.N;
                    if (d63Var4 != null) {
                        d63Var4.z0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
