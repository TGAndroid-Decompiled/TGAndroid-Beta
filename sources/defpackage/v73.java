package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class v73 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final h07 b;
    public final int c;
    public final int d;
    public final z73 e;

    public v73(z73 z73Var, h07 h07Var, int i, int i2, byte b) {
        this.a = b;
        this.e = z73Var;
        this.b = h07Var;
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
        h07 h07Var = this.b;
        z73 z73Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                z73Var.l(false);
                CropAreaView cropAreaView = z73Var.a;
                if (h07Var != null) {
                    float f5 = h07Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        y73 y73Var = z73Var.Q;
                        if (y73Var != null) {
                            y73Var.F0(true);
                        }
                    }
                    z73Var.setFreeform(h07Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = h07Var.k;
                    if (i3 != 90 && i3 != 270) {
                        x73 x73Var = z73Var.P;
                        f = x73Var.a;
                        f2 = x73Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        x73 x73Var2 = z73Var.P;
                        f = x73Var2.b;
                        f2 = x73Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (z73Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = z73Var.getCurrentWidth();
                        int currentHeight = z73Var.getCurrentHeight();
                        if ((i3 + z73Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, z73Var.y);
                    }
                    z73Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * h07Var.e) / h07Var.f);
                    x73 x73Var3 = z73Var.P;
                    x73Var3.j = h07Var.l;
                    x73Var3.e(h07Var.d);
                    x73 x73Var4 = z73Var.P;
                    float f6 = h07Var.a * i;
                    float f7 = x73Var4.f;
                    x73Var4.g(f6 * f7, h07Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    x73 x73Var5 = z73Var.P;
                    x73Var5.f(h07Var.c * (max / x73Var5.f), 0.0f, 0.0f);
                    z73Var.r(false);
                    y73 y73Var2 = z73Var.Q;
                    if (y73Var2 != null) {
                        y73Var2.N0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                z73Var.l(false);
                CropAreaView cropAreaView2 = z73Var.a;
                if (h07Var != null) {
                    float f8 = h07Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        y73 y73Var3 = z73Var.Q;
                        if (y73Var3 != null) {
                            y73Var3.F0(true);
                        }
                    }
                    z73Var.setFreeform(h07Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = h07Var.k;
                    if (i4 != 90 && i4 != 270) {
                        x73 x73Var6 = z73Var.P;
                        f3 = x73Var6.a;
                        f4 = x73Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        x73 x73Var7 = z73Var.P;
                        f3 = x73Var7.b;
                        f4 = x73Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (z73Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = z73Var.getCurrentWidth();
                        int currentHeight2 = z73Var.getCurrentHeight();
                        if ((i4 + z73Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, z73Var.y);
                    }
                    z73Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * h07Var.e) / h07Var.f);
                    x73 x73Var8 = z73Var.P;
                    x73Var8.j = h07Var.l;
                    x73Var8.e(h07Var.d);
                    x73 x73Var9 = z73Var.P;
                    float f9 = h07Var.a * i;
                    float f10 = x73Var9.f;
                    x73Var9.g(f9 * f10, h07Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    x73 x73Var10 = z73Var.P;
                    x73Var10.f(h07Var.c * (max2 / x73Var10.f), 0.0f, 0.0f);
                    z73Var.r(false);
                    y73 y73Var4 = z73Var.Q;
                    if (y73Var4 != null) {
                        y73Var4.N0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
