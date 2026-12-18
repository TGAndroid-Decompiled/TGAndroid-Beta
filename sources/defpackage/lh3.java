package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
public final class lh3 extends ai0 {
    public static final hp9 w;
    public static final float[] x;
    public static final float[] y;
    public final ag0 h;
    public final uz5 i;
    public final uz5 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public hp9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        xu4 xu4Var = uz5.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        ygf.a(4, objArr);
        w = uz5.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public lh3(ag0 ag0Var, uz5 uz5Var, uz5 uz5Var2, boolean z) {
        super(1, z);
        this.h = ag0Var;
        this.i = uz5Var;
        this.j = uz5Var2;
        this.k = z;
        int[] iArr = {uz5Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance(cls, iArr);
        this.m = (float[][]) Array.newInstance(cls, uz5Var2.size(), 16);
        this.n = c0e.g();
        this.o = c0e.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < uz5Var.size(); i2++) {
            i = Math.max(i, ((gy6) uz5Var.get(i2)).c());
        }
        this.q = i;
    }

    public static lh3 j(Context context, hp9 hp9Var, List list, rp2 rp2Var, int i) {
        boolean z;
        int i2;
        int i3;
        boolean h = rp2.h(rp2Var);
        boolean z2 = false;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        if (h) {
            i2 = 2131624343;
        } else {
            i2 = 2131624342;
        }
        if (h) {
            i3 = 2131624036;
        } else if (z) {
            i3 = 2131624043;
        } else if (list.isEmpty()) {
            i3 = 2131624032;
        } else {
            i3 = 2131624038;
        }
        ag0 k = k(context, i2, i3);
        int i4 = rp2Var.c;
        if (h) {
            if (i4 == 7 || i4 == 6) {
                z2 = true;
            }
            nif.f(z2);
            k.i(i4, "uOutputColorTransfer");
        } else if (z) {
            if (i4 == 3 || i4 == 10) {
                z2 = true;
            }
            nif.f(z2);
            k.i(i4, "uOutputColorTransfer");
        }
        return new lh3(k, uz5.q(hp9Var), uz5.q(list), h);
    }

    public static ag0 k(Context context, int i, int i2) {
        try {
            ag0 ag0Var = new ag0(context, i, i2);
            ag0Var.h("uTexTransformationMatrix", c0e.g());
            return ag0Var;
        } catch (IOException | n85 e) {
            throw new kyc(e);
        }
    }

    public static lh3 l(ag0 ag0Var, rp2 rp2Var, rp2 rp2Var2, hp9 hp9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean h = rp2.h(rp2Var);
        int i = rp2Var.a;
        boolean z5 = false;
        if ((i == 1 || i == 2) && rp2Var2.a == 6) {
            z = true;
        } else {
            z = false;
        }
        int i2 = rp2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            if (i2 != 1 && i2 != 10 && i2 != 6 && i2 != 7) {
                z4 = false;
            } else {
                z4 = true;
            }
            nif.f(z4);
            ag0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            if (i2 != 1 && i2 != 6 && i2 != 7) {
                z3 = false;
            } else {
                z3 = true;
            }
            nif.f(z3);
            ag0Var.i(i2, "uOutputColorTransfer");
        } else {
            ag0Var.i(0, "uSdrWorkingColorSpace");
            if (i2 != 3 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            nif.f(z2);
            ag0Var.i(i2, "uOutputColorTransfer");
        }
        xu4 xu4Var = uz5.b;
        hp9 hp9Var2 = hp9.e;
        if (h || z) {
            z5 = true;
        }
        return new lh3(ag0Var, hp9Var, hp9Var2, z5);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z;
        boolean z2 = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                if (fArr4.length == 16) {
                    z = true;
                } else {
                    z = false;
                }
                nif.p("A 4x4 transformation matrix must have 16 elements", z);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z2 = true;
            }
        }
        return z2;
    }

    @Override
    public final h4b a(int i, int i2) {
        return a1e.b(this.i, i, i2);
    }

    @Override
    public final void h(int i, long j) {
        boolean z;
        boolean z2;
        int i2;
        float[] fArr;
        boolean z3;
        int i3;
        int i4;
        ag0 ag0Var = this.h;
        HashMap hashMap = (HashMap) ag0Var.f;
        uz5 uz5Var = this.j;
        int i5 = 1;
        int[] iArr = {uz5Var.size(), 16};
        int i6 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance(cls, iArr);
        if (uz5Var.size() <= 0) {
            boolean n = n(this.m, fArr2);
            float[] fArr3 = this.o;
            if (!n) {
                z = false;
            } else {
                Matrix.setIdentityM(fArr3, 0);
                if (uz5Var.size() <= 0) {
                    z = true;
                } else {
                    uz5Var.get(0).getClass();
                    nhc.g();
                    return;
                }
            }
            uz5 uz5Var2 = this.i;
            float[][] fArr4 = (float[][]) Array.newInstance(cls, uz5Var2.size(), 16);
            for (int i7 = 0; i7 < uz5Var2.size(); i7++) {
                fArr4[i7] = ((gy6) uz5Var2.get(i7)).b(j);
            }
            float[][] fArr5 = this.l;
            boolean n2 = n(fArr5, fArr4);
            int i8 = 3;
            float[] fArr6 = this.n;
            if (!n2) {
                z2 = z;
                i2 = 1;
                fArr = fArr6;
            } else {
                Matrix.setIdentityM(fArr6, 0);
                this.r = w;
                int length = fArr5.length;
                int i9 = 0;
                float[] fArr7 = fArr6;
                while (true) {
                    float[] fArr8 = this.p;
                    if (i9 < length) {
                        float[] fArr9 = fArr5[i9];
                        Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                        i2 = i5;
                        fArr = fArr7;
                        System.arraycopy(fArr8, i6, fArr, i6, fArr8.length);
                        hp9 d = a1e.d(fArr9, this.r);
                        if (d.d >= i8) {
                            z3 = i2;
                        } else {
                            z3 = i6;
                        }
                        nif.e("A polygon must have at least 3 vertices.", z3);
                        int i10 = 4;
                        nz5 nz5Var = new nz5(4);
                        nz5Var.d(d);
                        int i11 = i6;
                        sz5 sz5Var = nz5Var;
                        while (i11 < 6) {
                            float[] fArr10 = a1e.a[i11];
                            hp9 g = sz5Var.g();
                            nz5 nz5Var2 = new nz5(i10);
                            boolean z4 = z;
                            int i12 = 0;
                            while (i12 < g.d) {
                                float[] fArr11 = (float[]) g.get(i12);
                                int i13 = length;
                                float[] fArr12 = (float[]) g.get(((i3 + i12) - 1) % g.d);
                                if (a1e.c(fArr11, fArr10)) {
                                    if (!a1e.c(fArr12, fArr10)) {
                                        float[] a = a1e.a(fArr10, fArr10, fArr12, fArr11);
                                        if (!Arrays.equals(fArr11, a)) {
                                            nz5Var2.c(a);
                                        }
                                    }
                                    nz5Var2.c(fArr11);
                                } else if (a1e.c(fArr12, fArr10)) {
                                    float[] a2 = a1e.a(fArr10, fArr10, fArr12, fArr11);
                                    if (!Arrays.equals(fArr12, a2)) {
                                        nz5Var2.c(a2);
                                    }
                                }
                                i12++;
                                length = i13;
                            }
                            i11++;
                            sz5Var = nz5Var2;
                            z = z4;
                            i10 = 4;
                        }
                        z2 = z;
                        int i14 = length;
                        hp9 g2 = sz5Var.g();
                        this.r = g2;
                        if (g2.d < 3) {
                            break;
                        }
                        i9++;
                        fArr7 = fArr;
                        i5 = i2;
                        z = z2;
                        length = i14;
                        i6 = 0;
                        i8 = 3;
                    } else {
                        z2 = z;
                        i2 = i5;
                        int i15 = i6;
                        fArr = fArr7;
                        Matrix.invertM(fArr8, i15, fArr, i15);
                        this.r = a1e.d(fArr8, this.r);
                        break;
                    }
                }
                i6 = i2;
            }
            if (!z2 && i6 == 0) {
                i4 = 0;
            } else {
                i4 = i2;
            }
            if (this.r.d >= 3) {
                if (this.u && i4 == 0 && this.v) {
                    return;
                }
                try {
                    GLES20.glUseProgram(ag0Var.a);
                    c0e.d();
                    if (this.s != null) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            ag0Var.j(this.t, i2, "uGainmapTexSampler");
                            u4.m(ag0Var, this.s);
                        } else {
                            throw new IllegalStateException("Gainmaps not supported under API 34.");
                        }
                    }
                    int i16 = this.q;
                    g85 g85Var = (g85) hashMap.get("uTexSampler");
                    g85Var.getClass();
                    g85Var.e = i;
                    g85Var.f = false;
                    g85Var.g = i16;
                    ag0Var.h("uTransformationMatrix", fArr);
                    g85 g85Var2 = (g85) hashMap.get("uRgbMatrix");
                    if (g85Var2 != null) {
                        System.arraycopy(fArr3, 0, g85Var2.c, 0, fArr3.length);
                    }
                    hp9 hp9Var = this.r;
                    float[] fArr13 = new float[hp9Var.d << 2];
                    for (int i17 = 0; i17 < hp9Var.d; i17++) {
                        System.arraycopy(hp9Var.get(i17), 0, fArr13, i17 << 2, 4);
                    }
                    ag0Var.f("aFramePosition", fArr13);
                    ag0Var.b();
                    GLES20.glDrawArrays(6, 0, this.r.d);
                    c0e.d();
                    this.v = true;
                    return;
                } catch (n85 e) {
                    throw new kyc(e, j);
                }
            }
            return;
        }
        uz5Var.get(0).getClass();
        nhc.g();
    }

    @Override
    public final boolean i() {
        if (this.v && this.u) {
            return false;
        }
        return true;
    }

    public final void m(Gainmap gainmap) {
        if (this.k) {
            Gainmap gainmap2 = this.s;
            if (gainmap2 != null && gainmap2.getGamma() == gainmap.getGamma() && gainmap2.getRatioMax() == gainmap.getRatioMax() && gainmap2.getRatioMin() == gainmap.getRatioMin() && gainmap2.getEpsilonHdr() == gainmap.getEpsilonHdr() && gainmap2.getEpsilonSdr() == gainmap.getEpsilonSdr() && gainmap2.getDisplayRatioForFullHdr() == gainmap.getDisplayRatioForFullHdr() && gainmap2.getMinDisplayRatioForHdrTransition() == gainmap.getMinDisplayRatioForHdrTransition() && gainmap2.getGainmapContents() == gainmap.getGainmapContents() && gainmap2.getGainmapContents().getGenerationId() == gainmap.getGainmapContents().getGenerationId()) {
                return;
            }
            this.v = false;
            this.s = gainmap;
            int i = this.t;
            if (i == -1) {
                Bitmap gainmapContents = gainmap.getGainmapContents();
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                c0e.d();
                int i2 = iArr[0];
                c0e.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                c0e.b(3553, i2, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                c0e.d();
                this.t = i2;
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            c0e.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            c0e.b(3553, i, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            c0e.d();
        }
    }

    @Override
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    c0e.d();
                }
            } catch (n85 e) {
                throw new kyc(e);
            }
        } catch (n85 e2) {
            throw new kyc(e2);
        }
    }
}
