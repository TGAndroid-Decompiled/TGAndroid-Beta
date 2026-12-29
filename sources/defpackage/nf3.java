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
public final class nf3 extends ei0 {
    public static final gj9 w;
    public static final float[] x;
    public static final float[] y;
    public final fg0 h;
    public final fv5 i;
    public final fv5 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public gj9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        fxh.a(4, objArr);
        w = fv5.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public nf3(fg0 fg0Var, fv5 fv5Var, fv5 fv5Var2, boolean z) {
        super(1, z);
        this.h = fg0Var;
        this.i = fv5Var;
        this.j = fv5Var2;
        this.k = z;
        int[] iArr = {fv5Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance(cls, iArr);
        this.m = (float[][]) Array.newInstance(cls, fv5Var2.size(), 16);
        this.n = agg.g();
        this.o = agg.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < fv5Var.size(); i2++) {
            i = Math.max(i, ((st6) fv5Var.get(i2)).c());
        }
        this.q = i;
    }

    public static nf3 j(Context context, gj9 gj9Var, List list, xn2 xn2Var, int i) {
        boolean z;
        int i2;
        int i3;
        boolean h = xn2.h(xn2Var);
        boolean z2 = false;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        if (h) {
            i2 = 2131624344;
        } else {
            i2 = 2131624343;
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
        fg0 k = k(context, i2, i3);
        int i4 = xn2Var.c;
        if (h) {
            if (i4 == 7 || i4 == 6) {
                z2 = true;
            }
            wyh.f(z2);
            k.i(i4, "uOutputColorTransfer");
        } else if (z) {
            if (i4 == 3 || i4 == 10) {
                z2 = true;
            }
            wyh.f(z2);
            k.i(i4, "uOutputColorTransfer");
        }
        return new nf3(k, fv5.q(gj9Var), fv5.q(list), h);
    }

    public static fg0 k(Context context, int i, int i2) {
        try {
            fg0 fg0Var = new fg0(context, i, i2);
            fg0Var.h("uTexTransformationMatrix", agg.g());
            return fg0Var;
        } catch (IOException | p55 e) {
            throw new hef(e);
        }
    }

    public static nf3 l(fg0 fg0Var, xn2 xn2Var, xn2 xn2Var2, gj9 gj9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean h = xn2.h(xn2Var);
        int i = xn2Var.a;
        boolean z5 = false;
        if ((i == 1 || i == 2) && xn2Var2.a == 6) {
            z = true;
        } else {
            z = false;
        }
        int i2 = xn2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            if (i2 != 1 && i2 != 10 && i2 != 6 && i2 != 7) {
                z4 = false;
            } else {
                z4 = true;
            }
            wyh.f(z4);
            fg0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            if (i2 != 1 && i2 != 6 && i2 != 7) {
                z3 = false;
            } else {
                z3 = true;
            }
            wyh.f(z3);
            fg0Var.i(i2, "uOutputColorTransfer");
        } else {
            fg0Var.i(0, "uSdrWorkingColorSpace");
            if (i2 != 3 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            wyh.f(z2);
            fg0Var.i(i2, "uOutputColorTransfer");
        }
        yr4 yr4Var = fv5.b;
        gj9 gj9Var2 = gj9.e;
        if (h || z) {
            z5 = true;
        }
        return new nf3(fg0Var, gj9Var, gj9Var2, z5);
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
                wyh.p("A 4x4 transformation matrix must have 16 elements", z);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z2 = true;
            }
        }
        return z2;
    }

    @Override
    public final pwa a(int i, int i2) {
        return zgg.b(this.i, i, i2);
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
        fg0 fg0Var = this.h;
        HashMap hashMap = (HashMap) fg0Var.f;
        fv5 fv5Var = this.j;
        int i5 = 1;
        int[] iArr = {fv5Var.size(), 16};
        int i6 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance(cls, iArr);
        if (fv5Var.size() <= 0) {
            boolean n = n(this.m, fArr2);
            float[] fArr3 = this.o;
            if (!n) {
                z = false;
            } else {
                Matrix.setIdentityM(fArr3, 0);
                if (fv5Var.size() <= 0) {
                    z = true;
                } else {
                    fv5Var.get(0).getClass();
                    cze.e();
                    return;
                }
            }
            fv5 fv5Var2 = this.i;
            float[][] fArr4 = (float[][]) Array.newInstance(cls, fv5Var2.size(), 16);
            for (int i7 = 0; i7 < fv5Var2.size(); i7++) {
                fArr4[i7] = ((st6) fv5Var2.get(i7)).b(j);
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
                        gj9 d = zgg.d(fArr9, this.r);
                        if (d.d >= i8) {
                            z3 = i2;
                        } else {
                            z3 = i6;
                        }
                        wyh.e("A polygon must have at least 3 vertices.", z3);
                        int i10 = 4;
                        yu5 yu5Var = new yu5(4);
                        yu5Var.d(d);
                        int i11 = i6;
                        dv5 dv5Var = yu5Var;
                        while (i11 < 6) {
                            float[] fArr10 = zgg.a[i11];
                            gj9 g = dv5Var.g();
                            yu5 yu5Var2 = new yu5(i10);
                            boolean z4 = z;
                            int i12 = 0;
                            while (i12 < g.d) {
                                float[] fArr11 = (float[]) g.get(i12);
                                int i13 = length;
                                float[] fArr12 = (float[]) g.get(((i3 + i12) - 1) % g.d);
                                if (zgg.c(fArr11, fArr10)) {
                                    if (!zgg.c(fArr12, fArr10)) {
                                        float[] a = zgg.a(fArr10, fArr10, fArr12, fArr11);
                                        if (!Arrays.equals(fArr11, a)) {
                                            yu5Var2.c(a);
                                        }
                                    }
                                    yu5Var2.c(fArr11);
                                } else if (zgg.c(fArr12, fArr10)) {
                                    float[] a2 = zgg.a(fArr10, fArr10, fArr12, fArr11);
                                    if (!Arrays.equals(fArr12, a2)) {
                                        yu5Var2.c(a2);
                                    }
                                }
                                i12++;
                                length = i13;
                            }
                            i11++;
                            dv5Var = yu5Var2;
                            z = z4;
                            i10 = 4;
                        }
                        z2 = z;
                        int i14 = length;
                        gj9 g2 = dv5Var.g();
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
                        this.r = zgg.d(fArr8, this.r);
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
                    GLES20.glUseProgram(fg0Var.a);
                    agg.d();
                    if (this.s != null) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            fg0Var.j(this.t, i2, "uGainmapTexSampler");
                            u4.s(fg0Var, this.s);
                        } else {
                            throw new IllegalStateException("Gainmaps not supported under API 34.");
                        }
                    }
                    int i16 = this.q;
                    i55 i55Var = (i55) hashMap.get("uTexSampler");
                    i55Var.getClass();
                    i55Var.e = i;
                    i55Var.f = false;
                    i55Var.g = i16;
                    fg0Var.h("uTransformationMatrix", fArr);
                    i55 i55Var2 = (i55) hashMap.get("uRgbMatrix");
                    if (i55Var2 != null) {
                        System.arraycopy(fArr3, 0, i55Var2.c, 0, fArr3.length);
                    }
                    gj9 gj9Var = this.r;
                    float[] fArr13 = new float[gj9Var.d << 2];
                    for (int i17 = 0; i17 < gj9Var.d; i17++) {
                        System.arraycopy(gj9Var.get(i17), 0, fArr13, i17 << 2, 4);
                    }
                    fg0Var.f("aFramePosition", fArr13);
                    fg0Var.b();
                    GLES20.glDrawArrays(6, 0, this.r.d);
                    agg.d();
                    this.v = true;
                    return;
                } catch (p55 e) {
                    throw new hef(e, j);
                }
            }
            return;
        }
        fv5Var.get(0).getClass();
        cze.e();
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
                agg.d();
                int i2 = iArr[0];
                agg.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                agg.b(3553, i2, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                agg.d();
                this.t = i2;
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            agg.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            agg.b(3553, i, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            agg.d();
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
                    agg.d();
                }
            } catch (p55 e) {
                throw new hef(e);
            }
        } catch (p55 e2) {
            throw new hef(e2);
        }
    }
}
