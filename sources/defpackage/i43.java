package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class i43 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final mq6 b;
    public final int c;
    public final int d;
    public final m43 e;

    public i43(m43 m43Var, mq6 mq6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = m43Var;
        this.b = mq6Var;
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
        mq6 mq6Var = this.b;
        m43 m43Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                m43Var.l(false);
                CropAreaView cropAreaView = m43Var.a;
                if (mq6Var != null) {
                    float f5 = mq6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        l43 l43Var = m43Var.N;
                        if (l43Var != null) {
                            l43Var.F0(true);
                        }
                    }
                    m43Var.setFreeform(mq6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = mq6Var.k;
                    if (i3 != 90 && i3 != 270) {
                        k43 k43Var = m43Var.M;
                        f = k43Var.a;
                        f2 = k43Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        k43 k43Var2 = m43Var.M;
                        f = k43Var2.b;
                        f2 = k43Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (m43Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = m43Var.getCurrentWidth();
                        int currentHeight = m43Var.getCurrentHeight();
                        if ((i3 + m43Var.M.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, m43Var.y);
                    }
                    m43Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * mq6Var.e) / mq6Var.f);
                    k43 k43Var3 = m43Var.M;
                    k43Var3.j = mq6Var.l;
                    k43Var3.e(mq6Var.d);
                    k43 k43Var4 = m43Var.M;
                    float f6 = mq6Var.a * i;
                    float f7 = k43Var4.f;
                    k43Var4.g(f6 * f7, mq6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    k43 k43Var5 = m43Var.M;
                    k43Var5.f(mq6Var.c * (max / k43Var5.f), 0.0f, 0.0f);
                    m43Var.r(false);
                    l43 l43Var2 = m43Var.N;
                    if (l43Var2 != null) {
                        l43Var2.S0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                m43Var.l(false);
                CropAreaView cropAreaView2 = m43Var.a;
                if (mq6Var != null) {
                    float f8 = mq6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        l43 l43Var3 = m43Var.N;
                        if (l43Var3 != null) {
                            l43Var3.F0(true);
                        }
                    }
                    m43Var.setFreeform(mq6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = mq6Var.k;
                    if (i4 != 90 && i4 != 270) {
                        k43 k43Var6 = m43Var.M;
                        f3 = k43Var6.a;
                        f4 = k43Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        k43 k43Var7 = m43Var.M;
                        f3 = k43Var7.b;
                        f4 = k43Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (m43Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = m43Var.getCurrentWidth();
                        int currentHeight2 = m43Var.getCurrentHeight();
                        if ((i4 + m43Var.M.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, m43Var.y);
                    }
                    m43Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * mq6Var.e) / mq6Var.f);
                    k43 k43Var8 = m43Var.M;
                    k43Var8.j = mq6Var.l;
                    k43Var8.e(mq6Var.d);
                    k43 k43Var9 = m43Var.M;
                    float f9 = mq6Var.a * i;
                    float f10 = k43Var9.f;
                    k43Var9.g(f9 * f10, mq6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    k43 k43Var10 = m43Var.M;
                    k43Var10.f(mq6Var.c * (max2 / k43Var10.f), 0.0f, 0.0f);
                    m43Var.r(false);
                    l43 l43Var4 = m43Var.N;
                    if (l43Var4 != null) {
                        l43Var4.S0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
