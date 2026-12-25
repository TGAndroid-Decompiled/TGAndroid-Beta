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
public final class oi3 extends aj0 {
    public static final zp9 w;
    public static final float[] x;
    public static final float[] y;
    public final bh0 h;
    public final x06 i;
    public final x06 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public zp9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        zv4 zv4Var = x06.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        fif.a(4, objArr);
        w = x06.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public oi3(bh0 bh0Var, x06 x06Var, x06 x06Var2, boolean z) {
        super(1, z);
        this.h = bh0Var;
        this.i = x06Var;
        this.j = x06Var2;
        this.k = z;
        int[] iArr = {x06Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance(cls, iArr);
        this.m = (float[][]) Array.newInstance(cls, x06Var2.size(), 16);
        this.n = i1e.g();
        this.o = i1e.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            i = Math.max(i, ((cz6) x06Var.get(i2)).c());
        }
        this.q = i;
    }

    public static oi3 j(Context context, zp9 zp9Var, List list, rq2 rq2Var, int i) {
        boolean z;
        int i2;
        int i3;
        boolean h = rq2.h(rq2Var);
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
        bh0 k = k(context, i2, i3);
        int i4 = rq2Var.c;
        if (h) {
            if (i4 == 7 || i4 == 6) {
                z2 = true;
            }
            tjf.f(z2);
            k.i(i4, "uOutputColorTransfer");
        } else if (z) {
            if (i4 == 3 || i4 == 10) {
                z2 = true;
            }
            tjf.f(z2);
            k.i(i4, "uOutputColorTransfer");
        }
        return new oi3(k, x06.q(zp9Var), x06.q(list), h);
    }

    public static bh0 k(Context context, int i, int i2) {
        try {
            bh0 bh0Var = new bh0(context, i, i2);
            bh0Var.h("uTexTransformationMatrix", i1e.g());
            return bh0Var;
        } catch (IOException | u95 e) {
            throw new jzc(e);
        }
    }

    public static oi3 l(bh0 bh0Var, rq2 rq2Var, rq2 rq2Var2, zp9 zp9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean h = rq2.h(rq2Var);
        int i = rq2Var.a;
        boolean z5 = false;
        if ((i == 1 || i == 2) && rq2Var2.a == 6) {
            z = true;
        } else {
            z = false;
        }
        int i2 = rq2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            if (i2 != 1 && i2 != 10 && i2 != 6 && i2 != 7) {
                z4 = false;
            } else {
                z4 = true;
            }
            tjf.f(z4);
            bh0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            if (i2 != 1 && i2 != 6 && i2 != 7) {
                z3 = false;
            } else {
                z3 = true;
            }
            tjf.f(z3);
            bh0Var.i(i2, "uOutputColorTransfer");
        } else {
            bh0Var.i(0, "uSdrWorkingColorSpace");
            if (i2 != 3 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            tjf.f(z2);
            bh0Var.i(i2, "uOutputColorTransfer");
        }
        zv4 zv4Var = x06.b;
        zp9 zp9Var2 = zp9.e;
        if (h || z) {
            z5 = true;
        }
        return new oi3(bh0Var, zp9Var, zp9Var2, z5);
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
                tjf.p("A 4x4 transformation matrix must have 16 elements", z);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z2 = true;
            }
        }
        return z2;
    }

    @Override
    public final e5b a(int i, int i2) {
        return h2e.b(this.i, i, i2);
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
        bh0 bh0Var = this.h;
        HashMap hashMap = (HashMap) bh0Var.f;
        x06 x06Var = this.j;
        int i5 = 1;
        int[] iArr = {x06Var.size(), 16};
        int i6 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance(cls, iArr);
        if (x06Var.size() <= 0) {
            boolean n = n(this.m, fArr2);
            float[] fArr3 = this.o;
            if (!n) {
                z = false;
            } else {
                Matrix.setIdentityM(fArr3, 0);
                if (x06Var.size() <= 0) {
                    z = true;
                } else {
                    x06Var.get(0).getClass();
                    qac.n();
                    return;
                }
            }
            x06 x06Var2 = this.i;
            float[][] fArr4 = (float[][]) Array.newInstance(cls, x06Var2.size(), 16);
            for (int i7 = 0; i7 < x06Var2.size(); i7++) {
                fArr4[i7] = ((cz6) x06Var2.get(i7)).b(j);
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
                        zp9 d = h2e.d(fArr9, this.r);
                        if (d.d >= i8) {
                            z3 = i2;
                        } else {
                            z3 = i6;
                        }
                        tjf.e("A polygon must have at least 3 vertices.", z3);
                        int i10 = 4;
                        q06 q06Var = new q06(4);
                        q06Var.d(d);
                        int i11 = i6;
                        v06 v06Var = q06Var;
                        while (i11 < 6) {
                            float[] fArr10 = h2e.a[i11];
                            zp9 g = v06Var.g();
                            q06 q06Var2 = new q06(i10);
                            boolean z4 = z;
                            int i12 = 0;
                            while (i12 < g.d) {
                                float[] fArr11 = (float[]) g.get(i12);
                                int i13 = length;
                                float[] fArr12 = (float[]) g.get(((i3 + i12) - 1) % g.d);
                                if (h2e.c(fArr11, fArr10)) {
                                    if (!h2e.c(fArr12, fArr10)) {
                                        float[] a = h2e.a(fArr10, fArr10, fArr12, fArr11);
                                        if (!Arrays.equals(fArr11, a)) {
                                            q06Var2.c(a);
                                        }
                                    }
                                    q06Var2.c(fArr11);
                                } else if (h2e.c(fArr12, fArr10)) {
                                    float[] a2 = h2e.a(fArr10, fArr10, fArr12, fArr11);
                                    if (!Arrays.equals(fArr12, a2)) {
                                        q06Var2.c(a2);
                                    }
                                }
                                i12++;
                                length = i13;
                            }
                            i11++;
                            v06Var = q06Var2;
                            z = z4;
                            i10 = 4;
                        }
                        z2 = z;
                        int i14 = length;
                        zp9 g2 = v06Var.g();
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
                        this.r = h2e.d(fArr8, this.r);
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
                    GLES20.glUseProgram(bh0Var.a);
                    i1e.d();
                    if (this.s != null) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            bh0Var.j(this.t, i2, "uGainmapTexSampler");
                            u4.m(bh0Var, this.s);
                        } else {
                            throw new IllegalStateException("Gainmaps not supported under API 34.");
                        }
                    }
                    int i16 = this.q;
                    n95 n95Var = (n95) hashMap.get("uTexSampler");
                    n95Var.getClass();
                    n95Var.e = i;
                    n95Var.f = false;
                    n95Var.g = i16;
                    bh0Var.h("uTransformationMatrix", fArr);
                    n95 n95Var2 = (n95) hashMap.get("uRgbMatrix");
                    if (n95Var2 != null) {
                        System.arraycopy(fArr3, 0, n95Var2.c, 0, fArr3.length);
                    }
                    zp9 zp9Var = this.r;
                    float[] fArr13 = new float[zp9Var.d << 2];
                    for (int i17 = 0; i17 < zp9Var.d; i17++) {
                        System.arraycopy(zp9Var.get(i17), 0, fArr13, i17 << 2, 4);
                    }
                    bh0Var.f("aFramePosition", fArr13);
                    bh0Var.b();
                    GLES20.glDrawArrays(6, 0, this.r.d);
                    i1e.d();
                    this.v = true;
                    return;
                } catch (u95 e) {
                    throw new jzc(e, j);
                }
            }
            return;
        }
        x06Var.get(0).getClass();
        qac.n();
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
                i1e.d();
                int i2 = iArr[0];
                i1e.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                i1e.b(3553, i2, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                i1e.d();
                this.t = i2;
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            i1e.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            i1e.b(3553, i, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            i1e.d();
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
                    i1e.d();
                }
            } catch (u95 e) {
                throw new jzc(e);
            }
        } catch (u95 e2) {
            throw new jzc(e2);
        }
    }
}
