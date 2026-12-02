package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.nio.charset.StandardCharsets;
public final class o6d {
    public static final PorterDuff.Mode[] Y = {null, PorterDuff.Mode.SRC_IN, PorterDuff.Mode.SRC_OUT, PorterDuff.Mode.SRC_ATOP, PorterDuff.Mode.DST_OVER, PorterDuff.Mode.DST_IN, PorterDuff.Mode.DST_OUT, PorterDuff.Mode.DST_ATOP, PorterDuff.Mode.ADD, PorterDuff.Mode.SRC, PorterDuff.Mode.XOR, PorterDuff.Mode.MULTIPLY, PorterDuff.Mode.SCREEN, PorterDuff.Mode.OVERLAY, PorterDuff.Mode.DARKEN, PorterDuff.Mode.LIGHTEN};
    public float A;
    public float B;
    public float C;
    public float D;
    public int[] E;
    public float[] F;
    public int G;
    public int H;
    public float I;
    public float J;
    public float K;
    public float[] L;
    public int M;
    public int N;
    public int O;
    public String P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public boolean U;
    public boolean V;
    public volatile long W;
    public long X;
    public final Paint a = new Paint(3);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public final Paint d;
    private final Path e;
    private final Path f;
    public final Matrix g;
    public final Matrix h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final RectF l;
    public final Rect m;
    public final int n;
    public Bitmap o;
    public Bitmap p;
    public Canvas q;
    public int r;
    public int s;
    public int[] t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public o6d(int i) {
        Paint paint = new Paint();
        this.d = paint;
        this.e = new Path();
        this.f = new Path();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new float[9];
        this.j = new float[6];
        this.k = new float[8];
        this.l = new RectF();
        this.m = new Rect();
        this.s = -1;
        this.n = i;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static void b(int r3, android.graphics.Paint r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6d.b(int, android.graphics.Paint):void");
    }

    public final void a(Paint paint) {
        int[] iArr;
        if (this.x != 0 && (iArr = this.E) != null) {
            float[] fArr = this.F;
            paint.setColor(-16777216);
            int i = this.x;
            float[] fArr2 = this.j;
            if (i == 1) {
                paint.setShader(new LinearGradient(fArr2[0], fArr2[1], fArr2[2], fArr2[3], iArr, fArr, Shader.TileMode.CLAMP));
                return;
            } else if (i == 2) {
                float f = fArr2[2];
                float max = Math.max(fArr2[5], 0.01f);
                if (f > 0.0f && f < max) {
                    float[] fArr3 = new float[fArr.length];
                    for (int i2 = 0; i2 < fArr.length; i2++) {
                        float f2 = f / max;
                        fArr3[i2] = jg4.A(1.0f, f2, fArr[i2], f2);
                    }
                    fArr = fArr3;
                }
                paint.setShader(new RadialGradient(fArr2[3], fArr2[4], max, iArr, fArr, Shader.TileMode.CLAMP));
                return;
            } else {
                SweepGradient sweepGradient = new SweepGradient(fArr2[1], fArr2[2], iArr, fArr);
                Matrix matrix = new Matrix();
                matrix.setRotate((float) Math.toDegrees(fArr2[0]), fArr2[1], fArr2[2]);
                sweepGradient.setLocalMatrix(matrix);
                paint.setShader(sweepGradient);
                return;
            }
        }
        paint.setShader(null);
        paint.setColor(this.y);
    }

    public final void c(android.graphics.Canvas r23, defpackage.n6d r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6d.c(android.graphics.Canvas, n6d):void");
    }

    public final void d(Paint paint) {
        Paint.Cap cap;
        Paint.Join join;
        int i;
        paint.setStrokeWidth(this.I);
        int i2 = this.G;
        if (i2 == 1) {
            cap = Paint.Cap.ROUND;
        } else if (i2 == 2) {
            cap = Paint.Cap.SQUARE;
        } else {
            cap = Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
        int i3 = this.H;
        if (i3 == 1) {
            join = Paint.Join.ROUND;
        } else if (i3 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
        paint.setStrokeMiter(this.J);
        paint.setPathEffect(null);
        float[] fArr = this.L;
        if (fArr != null) {
            int length = fArr.length;
            if (length % 2 == 1) {
                i = length << 1;
            } else {
                i = length;
            }
            float[] fArr2 = new float[i];
            float f = 0.0f;
            for (int i4 = 0; i4 < i; i4++) {
                float max = Math.max(0.0f, this.L[i4 % length]);
                fArr2[i4] = max;
                f += max;
            }
            if (f > 0.0f) {
                paint.setPathEffect(new DashPathEffect(fArr2, this.K));
            }
        }
    }

    public final void e(int i) {
        if (i >= 0 && i <= this.t.length - this.u) {
            return;
        }
        of6.i("Canvas batch: count");
    }

    public final float f() {
        int[] iArr = this.t;
        int i = this.u;
        this.u = i + 1;
        return Float.intBitsToFloat(iArr[i]);
    }

    public final void g(Path path, boolean z) {
        int i;
        path.rewind();
        int[] iArr = this.t;
        int i2 = this.u;
        int i3 = i2 + 1;
        this.u = i3;
        int i4 = iArr[i2];
        this.u = i2 + 2;
        int i5 = iArr[i3];
        e(i4);
        if (i5 >= 0) {
            int[] iArr2 = this.t;
            int length = iArr2.length;
            int i6 = this.u;
            if (i5 <= (length - i6) - i4) {
                int i7 = i6 + i4;
                int i8 = i7 + i5;
                int i9 = i7;
                for (int i10 = i6; i10 < i7; i10++) {
                    int i11 = iArr2[i10];
                    if (i11 != 0 && i11 != 1) {
                        if (i11 == 2) {
                            i = 4;
                        } else if (i11 == 3) {
                            i = 6;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 2;
                    }
                    if (i + i9 <= i8) {
                        if (i11 != 0) {
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    if (i11 != 3) {
                                        if (i11 == 4) {
                                            path.close();
                                        }
                                    } else {
                                        path.cubicTo(Float.intBitsToFloat(iArr2[i9]), Float.intBitsToFloat(iArr2[i9 + 1]), Float.intBitsToFloat(iArr2[i9 + 2]), Float.intBitsToFloat(iArr2[i9 + 3]), Float.intBitsToFloat(iArr2[i9 + 4]), Float.intBitsToFloat(iArr2[i9 + 5]));
                                        i9 += 6;
                                    }
                                } else {
                                    path.quadTo(Float.intBitsToFloat(iArr2[i9]), Float.intBitsToFloat(iArr2[i9 + 1]), Float.intBitsToFloat(iArr2[i9 + 2]), Float.intBitsToFloat(iArr2[i9 + 3]));
                                    i9 += 4;
                                }
                            } else {
                                path.lineTo(Float.intBitsToFloat(iArr2[i9]), Float.intBitsToFloat(iArr2[i9 + 1]));
                            }
                        } else {
                            path.moveTo(Float.intBitsToFloat(iArr2[i9]), Float.intBitsToFloat(iArr2[i9 + 1]));
                        }
                        i9 += 2;
                    } else {
                        of6.i("Canvas batch: path");
                        return;
                    }
                }
                this.u = i4 + i5 + this.u;
                if (z) {
                    path.setFillType(Path.FillType.WINDING);
                    return;
                }
                return;
            }
        }
        of6.i("Canvas batch: count");
    }

    public final void h(n6d n6dVar) {
        boolean z;
        Path.FillType fillType;
        boolean z2;
        int i;
        boolean z3;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        long j;
        float f6;
        int[] iArr;
        boolean z4;
        int i2;
        Path.FillType fillType2;
        int[] iArr2 = this.t;
        int i3 = this.u;
        int i4 = i3 + 1;
        this.u = i4;
        int i5 = iArr2[i3];
        this.v = i5;
        if (i5 == 0) {
            this.o.eraseColor(0);
        } else if (i5 == 6) {
            int f7 = (int) f();
            int f8 = (int) f();
            int[] iArr3 = this.t;
            int i6 = this.u;
            int i7 = i6 + 1;
            this.u = i7;
            int i8 = iArr3[i6];
            int i9 = i6 + 2;
            this.u = i9;
            int i10 = iArr3[i7];
            int i11 = i6 + 3;
            this.u = i11;
            int i12 = iArr3[i9];
            if (i12 >= 0) {
                long j2 = i12;
                if (((3 + j2) >> 2) <= iArr3.length - i11) {
                    this.u = ((i12 + 3) >> 2) + i11;
                    if (i8 > 0 && i10 > 0 && j2 == ((i8 * i10) << 2)) {
                        int max = Math.max(0, f7);
                        int max2 = Math.max(0, f8);
                        int min = Math.min(this.o.getWidth(), f7 + i8);
                        int min2 = Math.min(this.o.getHeight(), i10 + f8);
                        if (min > max && min2 > max2) {
                            int i13 = min - max;
                            int i14 = min2 - max2;
                            int[] iArr4 = new int[i13 * i14];
                            for (int i15 = max2; i15 < min2; i15++) {
                                int i16 = max;
                                while (i16 < min) {
                                    int i17 = this.t[(i16 - f7) + cq1.h(i15, f8, i8, i11)];
                                    iArr4[(i16 - max) + ((i15 - max2) * i13)] = ((-16711936) & i17) | ((i17 & 255) << 16) | ((i17 >>> 16) & 255);
                                    i16++;
                                    f7 = f7;
                                }
                            }
                            this.o.setPixels(iArr4, 0, i13, max, max2, i13, i14);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            of6.i("Canvas batch: pixels");
        } else {
            this.u = i3 + 2;
            int i18 = iArr2[i4];
            e(i18);
            if (i18 > 0) {
                this.q.save();
                for (int i19 = 0; i19 < i18; i19++) {
                    g(this.f, false);
                    Path path = this.f;
                    int[] iArr5 = this.t;
                    int i20 = this.u;
                    this.u = i20 + 1;
                    if (iArr5[i20] != 0) {
                        fillType2 = Path.FillType.EVEN_ODD;
                    } else {
                        fillType2 = Path.FillType.WINDING;
                    }
                    path.setFillType(fillType2);
                    this.q.clipPath(this.f);
                }
            }
            int i21 = this.v;
            if (i21 == 1 || i21 == 2 || i21 == 3) {
                Path path2 = this.e;
                if (i21 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                g(path2, z);
            }
            int i22 = this.v;
            if (i22 == 3) {
                this.q.drawPath(this.e, this.d);
            } else {
                int[] iArr6 = this.t;
                if (i22 == 1 || i22 == 2) {
                    Path path3 = this.e;
                    if (iArr6[this.u] != 0) {
                        fillType = Path.FillType.EVEN_ODD;
                    } else {
                        fillType = Path.FillType.WINDING;
                    }
                    path3.setFillType(fillType);
                }
                this.u++;
                float f9 = f();
                float[] fArr = this.i;
                fArr[0] = f9;
                fArr[3] = f();
                fArr[1] = f();
                fArr[4] = f();
                fArr[2] = f();
                fArr[5] = f();
                this.A = Math.max(0.0f, Math.min(1.0f, f()));
                int i23 = this.u;
                int i24 = i23 + 1;
                this.u = i24;
                this.w = iArr6[i23];
                int i25 = i23 + 2;
                this.u = i25;
                if (iArr6[i24] != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.z = 0;
                if (z2) {
                    this.u = i23 + 3;
                    this.z = iArr6[i25];
                    this.B = f();
                    this.C = f();
                    this.D = f();
                }
                int i26 = this.v;
                if (i26 == 1 || i26 == 2 || i26 == 4) {
                    int i27 = this.u;
                    int i28 = i27 + 1;
                    this.u = i28;
                    int i29 = iArr6[i27];
                    this.x = i29;
                    this.E = null;
                    this.F = null;
                    this.y = 0;
                    if (i29 == 0) {
                        this.u = i27 + 2;
                        this.y = iArr6[i28];
                    } else {
                        for (int i30 = 0; i30 < 6; i30++) {
                            this.j[i30] = f();
                        }
                        int[] iArr7 = this.t;
                        int i31 = this.u;
                        int i32 = i31 + 1;
                        this.u = i32;
                        int i33 = iArr7[i31];
                        if (i33 != 0) {
                            if (i33 >= 0 && i33 <= (iArr7.length - i32) / 2) {
                                int[] iArr8 = new int[Math.max(2, i33)];
                                if (i33 == 1) {
                                    i = 2;
                                } else {
                                    i = i33;
                                }
                                float[] fArr2 = new float[i];
                                for (int i34 = 0; i34 < i33; i34++) {
                                    float f10 = f();
                                    int[] iArr9 = this.t;
                                    int i35 = this.u;
                                    this.u = i35 + 1;
                                    iArr8[i34] = iArr9[i35];
                                    fArr2[i34] = Math.max(0.0f, Math.min(1.0f, f10));
                                }
                                if (i33 == 1) {
                                    iArr8[1] = iArr8[0];
                                    fArr2[0] = 0.0f;
                                    fArr2[1] = 1.0f;
                                }
                                this.E = iArr8;
                                this.F = fArr2;
                            } else {
                                of6.i("Canvas batch: stops");
                                return;
                            }
                        }
                    }
                }
                this.U = false;
                if (this.v == 4) {
                    int[] iArr10 = this.t;
                    int i36 = this.u;
                    int i37 = i36 + 1;
                    this.u = i37;
                    this.M = iArr10[i36];
                    this.u = i36 + 2;
                    int i38 = iArr10[i37];
                    if (i38 >= 0 && ((i38 + 3) >> 2) <= iArr10.length - i2) {
                        byte[] bArr = new byte[i38];
                        for (int i39 = 0; i39 < i38; i39++) {
                            bArr[i39] = (byte) (this.t[this.u + (i39 >> 2)] >>> ((i39 & 3) << 3));
                        }
                        this.u += (i38 + 3) >> 2;
                        this.P = new String(bArr, StandardCharsets.UTF_8);
                        this.Q = f();
                        this.R = f();
                        this.S = f();
                        this.T = f();
                        int[] iArr11 = this.t;
                        int i40 = this.u;
                        this.u = i40 + 1;
                        if (iArr11[i40] != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.U = z3;
                    } else {
                        of6.i("Canvas batch: bytes");
                        return;
                    }
                } else {
                    z3 = false;
                }
                if (this.v == 2 || z3) {
                    this.I = f();
                    int[] iArr12 = this.t;
                    int i41 = this.u;
                    int i42 = i41 + 1;
                    this.u = i42;
                    this.G = iArr12[i41];
                    this.u = i41 + 2;
                    this.H = iArr12[i42];
                    this.J = f();
                    int[] iArr13 = this.t;
                    int i43 = this.u;
                    this.u = i43 + 1;
                    int i44 = iArr13[i43];
                    e(i44);
                    this.L = null;
                    if (i44 > 0) {
                        this.L = new float[i44];
                        for (int i45 = 0; i45 < i44; i45++) {
                            this.L[i45] = f();
                        }
                    }
                    this.K = f();
                }
                if (this.v == 5) {
                    int i46 = this.u;
                    int i47 = i46 + 1;
                    this.u = i47;
                    this.N = iArr6[i46];
                    this.u = i46 + 2;
                    this.O = iArr6[i47];
                    for (int i48 = 0; i48 < 8; i48++) {
                        this.k[i48] = f();
                    }
                    int i49 = this.u;
                    this.u = i49 + 1;
                    if (iArr6[i49] != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.V = z4;
                }
                if (this.v == 1 && this.x == 0 && this.A == 1.0f && this.w == 0 && this.z == 0) {
                    int i50 = this.y;
                    Paint paint = this.b;
                    paint.setColor(i50);
                    this.q.drawPath(this.e, paint);
                } else {
                    int i51 = this.z;
                    Paint paint2 = this.c;
                    if (i51 != 0) {
                        long width = this.o.getWidth();
                        long height = this.o.getHeight();
                        float f11 = this.D / 2.0f;
                        f2 = 255.0f;
                        if (f11 > 0.5f) {
                            f3 = Math.min((f11 - 0.5f) / 0.57735f, 1024.0f);
                        } else {
                            f3 = 0.0f;
                        }
                        if (f3 > 0.0f) {
                            f = 1.0f;
                            f4 = 2.0f;
                            f5 = 0.5f;
                            j = (long) Math.ceil(utb.z(f3, 0.57735f, 0.5f, 3.0f));
                        } else {
                            f = 1.0f;
                            f4 = 2.0f;
                            f5 = 0.5f;
                            j = 0;
                        }
                        long j3 = j << 1;
                        long j4 = ((height + j3) * (width + j3)) + (width * height);
                        long j5 = this.X;
                        if (j4 <= 1073741824 - j5) {
                            this.X = j5 + j4;
                            Bitmap createBitmap = Bitmap.createBitmap(this.o.getWidth(), this.o.getHeight(), Bitmap.Config.ARGB_8888);
                            c(new Canvas(createBitmap), n6dVar);
                            Paint paint3 = new Paint(1);
                            float f12 = this.D / f4;
                            if (f12 > f5) {
                                f6 = Math.min((f12 - f5) / 0.57735f, 1024.0f);
                            } else {
                                f6 = 0.0f;
                            }
                            if (f6 > 0.0f) {
                                paint3.setMaskFilter(new BlurMaskFilter(f6, BlurMaskFilter.Blur.NORMAL));
                            }
                            Bitmap extractAlpha = createBitmap.extractAlpha(paint3, new int[2]);
                            paint2.reset();
                            paint2.setAlpha(Math.round(this.A * 255.0f));
                            b(this.w, paint2);
                            this.q.saveLayer(null, paint2);
                            Paint paint4 = new Paint(1);
                            paint4.setColor(this.z);
                            this.q.drawBitmap(extractAlpha, iArr[0] + this.B, iArr[1] + this.C, paint4);
                            this.q.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                            this.q.restore();
                            extractAlpha.recycle();
                            createBitmap.recycle();
                        }
                    } else {
                        f = 1.0f;
                        f2 = 255.0f;
                    }
                    if (this.A >= f && this.w == 0) {
                        c(this.q, n6dVar);
                    } else {
                        paint2.reset();
                        paint2.setAlpha(Math.round(this.A * f2));
                        b(this.w, paint2);
                        this.q.saveLayer(null, paint2);
                        c(this.q, n6dVar);
                        this.q.restore();
                    }
                }
            }
            if (i18 > 0) {
                this.q.restore();
            }
        }
    }

    public final synchronized void i() {
        Bitmap bitmap = this.o;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.o = null;
        this.q = null;
        this.p = null;
    }

    public final synchronized Bitmap j() {
        Bitmap copy;
        Bitmap bitmap = this.o;
        if (bitmap == null) {
            return null;
        }
        if (this.s != this.r || (copy = this.p) == null) {
            copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            this.p = copy;
            this.s = this.r;
        }
        return copy;
    }
}
