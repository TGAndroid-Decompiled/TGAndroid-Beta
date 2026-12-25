package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.Components.s;
public final class j0d extends View {
    public static final int k0 = 0;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public Bitmap O;
    public boolean P;
    public boolean Q;
    public long R;
    public ri S;
    public float T;
    public final float[] U;
    public final float[] V;
    public h0d W;
    public v44 a;
    public h36 a0;
    public float[] b;
    public ae1 b0;
    public final float[] c;
    public View c0;
    public final float[] d;
    public final int[] d0;
    public final short[] e;
    public final int[] e0;
    public final Paint f;
    public Bitmap f0;
    public final RectF g0;
    public final Paint h;
    public final RectF h0;
    public final Paint i0;
    public long j0;
    public final Paint n;
    public final RectF r;
    public final RectF s;
    public float w;
    public boolean x;
    public float y;

    public j0d(Context context) {
        super(context);
        this.c = new float[484];
        this.d = new float[484];
        this.e = new short[720];
        this.f = new Paint(3);
        this.h = new Paint(1);
        this.n = new Paint(3);
        this.r = new RectF();
        this.s = new RectF();
        this.L = 1.0f;
        this.U = new float[3];
        this.V = new float[3];
        this.d0 = new int[2];
        this.e0 = new int[2];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Paint(3);
        setVisibility(8);
        int i = 0;
        for (int i2 = 0; i2 < 120; i2++) {
            short s = (short) (i2 << 1);
            short s2 = (short) (s + 1);
            short s3 = (short) (s + 2);
            short[] sArr = this.e;
            sArr[i] = s;
            sArr[i + 1] = s2;
            sArr[i + 2] = s3;
            sArr[i + 3] = s2;
            int i3 = i + 5;
            sArr[i + 4] = (short) (s + 3);
            i += 6;
            sArr[i3] = s3;
        }
    }

    public static float a(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static float c(float f) {
        float a = a(f);
        return bxb.B(a, 2.0f, 3.0f, a * a);
    }

    public static float d(float f, float f2, float f3) {
        double sin;
        if (f <= 0.0f) {
            return 0.0f;
        }
        double d = 6.283185307179586d / f2;
        if (f3 >= 1.0f) {
            double d2 = f;
            sin = Math.exp((-d) * d2) * ((d * d2) + 1.0d);
        } else {
            double sqrt = Math.sqrt(1.0f - (f3 * f3)) * d;
            double d3 = f;
            double exp = Math.exp((-f3) * d * d3);
            double d4 = d3 * sqrt;
            sin = ((Math.sin(d4) * ((f3 * d) / sqrt)) + Math.cos(d4)) * exp;
        }
        return (float) (1.0d - sin);
    }

    public static void e(float f, float f2, float f3, float[] fArr) {
        if (f <= 0.0f) {
            fArr[2] = 0.0f;
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
            return;
        }
        double d = 6.283185307179586d / f2;
        double sqrt = Math.sqrt(1.0f - (f3 * f3)) * d;
        double d2 = f;
        double exp = Math.exp((-f3) * d * d2);
        double d3 = d2 * sqrt;
        double sin = 1.0d - (((Math.sin(d3) * ((f3 * d) / sqrt)) + Math.cos(d3)) * exp);
        double sin2 = Math.sin(d3) * (((exp * d) * d) / sqrt);
        fArr[0] = (float) sin;
        fArr[1] = (float) sin2;
        fArr[2] = (float) ((-(sin - 1.0d)) - (((f3 * 2.0f) * sin2) / d));
    }

    public final void b() {
        View view;
        Bitmap bitmap = this.f0;
        if (bitmap != null) {
            bitmap.recycle();
            this.f0 = null;
        }
        if (this.b0 != null && (view = this.c0) != null) {
            view.getOverlay().remove(this.b0);
        }
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        double d;
        float z2;
        float f2;
        float a;
        float f3;
        float f4;
        float f5;
        boolean z3;
        h0d h0dVar = this.W;
        if (h0dVar != null) {
            if (h0dVar.a(canvas)) {
                invalidate();
                return;
            }
            this.W = null;
            setVisibility(8);
            h36 h36Var = this.a0;
            this.a0 = null;
            if (h36Var != null) {
                h36Var.run();
            }
        } else if (this.Q && this.O != null) {
            float a2 = a((((float) (SystemClock.uptimeMillis() - this.R)) / 1000.0f) / this.w);
            if (a2 >= 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!this.P) {
                float f6 = a2 / 0.42f;
                float min = Math.min(f6, 1.0f);
                float c = c(1.0f - ((3.0f - (min * 2.0f)) * (min * min)));
                d = 3.141592653589793d;
                float a3 = a((a2 - 0.1f) / 0.9f);
                z2 = (1.0f - ((float) Math.pow(a3, 2.2d))) + (((float) Math.sin(Math.min(a2 / 0.24f, 1.0f) * 3.141592653589793d)) * 0.015f);
                f3 = 1.0f - c;
                f2 = a3 * a3;
                if (this.x) {
                    float f7 = 1.0f - a2;
                    f = 2.0f;
                    z2 = pl4.z(1.0f, (float) Math.pow(a2, 2.2d), this.y, this.J * this.w * a2 * f7 * f7);
                    float f8 = this.H;
                    f3 = (c(f6) * (1.0f - f8)) + f8;
                    f2 += (1.0f - c(a2 / 0.45f)) * this.I;
                } else {
                    f = 2.0f;
                }
                a = 0.0f;
            } else {
                f = 2.0f;
                d = 3.141592653589793d;
                float f9 = a2 * 0.5f;
                float[] fArr = this.U;
                e(f9, 0.46f, 0.84f, fArr);
                float[] fArr2 = this.V;
                e(f9 - 0.04f, 0.56f, 0.9f, fArr2);
                float c2 = c((a2 - 0.92f) / 0.08f);
                float f10 = fArr[0];
                z2 = pl4.z(1.0f, f10, c2, f10);
                float f11 = 1.0f - c2;
                this.N = fArr[1] * f11;
                float f12 = (1.0f - fArr2[0]) * f11;
                f2 = f12 * (-1.15f);
                a = a(fArr2[0]) * Math.min(Math.max((-fArr[2]) * 0.1f, -0.03f), 0.03f) * f11;
                f3 = f12;
            }
            this.K = z2;
            this.L = f3;
            this.M = f2;
            RectF rectF = this.r;
            float f13 = rectF.left;
            float f14 = rectF.top;
            float width = rectF.width();
            float height = rectF.height();
            RectF rectF2 = this.s;
            float centerX = rectF2.centerX();
            v44 v44Var = this.a;
            if (v44Var != null) {
                s sVar = (s) v44Var.b;
                r36 r36Var = (r36) v44Var.c;
                if (!Float.isNaN(sVar.n2)) {
                    f4 = sVar.n2;
                } else {
                    f4 = r36Var.g();
                }
            } else {
                f4 = 0.0f;
            }
            float f15 = centerX + f4;
            float centerY = rectF2.centerY();
            float width2 = rectF2.width() * 0.4f;
            float f16 = (width / f) + f13;
            float f17 = (height / f) + f14;
            float z4 = pl4.z(f14, centerY, z2, centerY);
            float max = Math.max(centerY - f14, 1.0f);
            float min2 = Math.min(height / max, 0.99f);
            float width3 = this.O.getWidth();
            int i = 0;
            int i2 = 0;
            while (i <= 120) {
                float f18 = i / 120.0f;
                int i3 = i;
                float min3 = Math.min((f18 * height) + z4, centerY);
                float a4 = a((min3 - f14) / max);
                float f19 = centerY;
                float h = pl4.h(1.0f, (float) Math.cos(a4 * d), 0.5f, f3);
                float z5 = pl4.z(1.0f, h, c((a4 - min2) / (1.0f - min2)), h);
                float f20 = (((f15 - width2) - f13) * z5) + f13;
                float f21 = f13 + width;
                float f22 = (((f15 + width2) - f21) * z5) + f21;
                float f23 = f14;
                float z6 = pl4.z(1.0f, a, min3 - f17, f17);
                int i4 = i2;
                float f24 = f2;
                double d2 = f2 * a4 * a4;
                float cos = (float) Math.cos(d2);
                float sin = (float) Math.sin(d2);
                int i5 = 0;
                while (i5 <= 1) {
                    float f25 = i5;
                    float f26 = f22;
                    float f27 = sin;
                    float f28 = bxb.f(a, 1.0f, pl4.z(f22, f20, f25, f20) - f16, f16);
                    float[] fArr3 = this.c;
                    fArr3[i4] = f28;
                    int i6 = i4 + 1;
                    fArr3[i6] = z6;
                    float f29 = f25 - 0.5f;
                    float f30 = f18 - 0.5f;
                    float f31 = width3 - 4.0f;
                    float f32 = f20;
                    float[] fArr4 = this.d;
                    fArr4[i4] = ((((f29 * cos) + 0.5f) - (f30 * f27)) * f31) + f;
                    fArr4[i6] = bs1.g(f30, cos, (f29 * f27) + 0.5f, f31, f);
                    i4 += 2;
                    i5++;
                    sin = f27;
                    f22 = f26;
                    f20 = f32;
                }
                i = i3 + 1;
                centerY = f19;
                f2 = f24;
                i2 = i4;
                f14 = f23;
            }
            int i7 = i2;
            if (Build.VERSION.SDK_INT < 29 && canvas.isHardwareAccelerated()) {
                canvas.drawBitmapMesh(this.O, 1, 120, this.c, 0, null, 0, this.n);
                f5 = 1.0f;
                z3 = false;
            } else {
                Canvas.VertexMode vertexMode = Canvas.VertexMode.TRIANGLES;
                short[] sArr = this.e;
                f5 = 1.0f;
                z3 = false;
                canvas.drawVertices(vertexMode, i7, this.c, 0, this.d, 0, null, 0, sArr, 0, sArr.length, this.f);
            }
            if (z) {
                this.Q = z3;
                setVisibility(8);
                ri riVar = this.S;
                if (riVar != null) {
                    this.S = null;
                    boolean z7 = this.P;
                    s sVar2 = (s) riVar.c;
                    if (riVar.b == sVar2.J1) {
                        if (z7) {
                            sVar2.x.setAlpha(f5);
                            return;
                        }
                        sVar2.v();
                        sVar2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            }
            invalidate();
        }
    }

    public void setShape(float[] fArr) {
        this.b = fArr;
    }
}
