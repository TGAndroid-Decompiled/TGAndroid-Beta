package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class e53 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final dq6 b;
    public final int c;
    public final int d;
    public final i53 e;

    public e53(i53 i53Var, dq6 dq6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = i53Var;
        this.b = dq6Var;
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
        dq6 dq6Var = this.b;
        i53 i53Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                i53Var.l(false);
                CropAreaView cropAreaView = i53Var.a;
                if (dq6Var != null) {
                    float f5 = dq6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        h53 h53Var = i53Var.N;
                        if (h53Var != null) {
                            h53Var.F0(true);
                        }
                    }
                    i53Var.setFreeform(dq6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = dq6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        g53 g53Var = i53Var.M;
                        f = g53Var.a;
                        f2 = g53Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        g53 g53Var2 = i53Var.M;
                        f = g53Var2.b;
                        f2 = g53Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (i53Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = i53Var.getCurrentWidth();
                        int currentHeight = i53Var.getCurrentHeight();
                        if ((i3 + i53Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, i53Var.y);
                    }
                    i53Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * dq6Var.e) / dq6Var.f);
                    g53 g53Var3 = i53Var.M;
                    g53Var3.j = dq6Var.l;
                    g53Var3.e(dq6Var.d);
                    g53 g53Var4 = i53Var.M;
                    float f6 = dq6Var.a * i;
                    float f7 = g53Var4.f;
                    g53Var4.g(f6 * f7, dq6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    g53 g53Var5 = i53Var.M;
                    g53Var5.f(dq6Var.c * (max / g53Var5.f), 0.0f, 0.0f);
                    i53Var.r(false);
                    h53 h53Var2 = i53Var.N;
                    if (h53Var2 != null) {
                        h53Var2.S0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                i53Var.l(false);
                CropAreaView cropAreaView2 = i53Var.a;
                if (dq6Var != null) {
                    float f8 = dq6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        h53 h53Var3 = i53Var.N;
                        if (h53Var3 != null) {
                            h53Var3.F0(true);
                        }
                    }
                    i53Var.setFreeform(dq6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = dq6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        g53 g53Var6 = i53Var.M;
                        f3 = g53Var6.a;
                        f4 = g53Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        g53 g53Var7 = i53Var.M;
                        f3 = g53Var7.b;
                        f4 = g53Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (i53Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = i53Var.getCurrentWidth();
                        int currentHeight2 = i53Var.getCurrentHeight();
                        if ((i4 + i53Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, i53Var.y);
                    }
                    i53Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * dq6Var.e) / dq6Var.f);
                    g53 g53Var8 = i53Var.M;
                    g53Var8.j = dq6Var.l;
                    g53Var8.e(dq6Var.d);
                    g53 g53Var9 = i53Var.M;
                    float f9 = dq6Var.a * i;
                    float f10 = g53Var9.f;
                    g53Var9.g(f9 * f10, dq6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    g53 g53Var10 = i53Var.M;
                    g53Var10.f(dq6Var.c * (max2 / g53Var10.f), 0.0f, 0.0f);
                    i53Var.r(false);
                    h53 h53Var4 = i53Var.N;
                    if (h53Var4 != null) {
                        h53Var4.S0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
