package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.LruCache;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
public final class rxe {
    public static volatile boolean j0;
    public static Bitmap[] m0;
    public static Bitmap[][] n0;
    public PorterDuffColorFilter A;
    public int B;
    public PorterDuffColorFilter C;
    public final RectF M;
    public Bitmap Q;
    public final Context R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Z;
    public final Runnable a;
    public float a0;
    public SweepGradient c0;
    public final SweepGradient d0;
    public final ComposeShader e0;
    public int f0;
    public boolean i0;
    public float q;
    public boolean r;
    public final SweepGradient v;
    public final SweepGradient w;
    public final ComposeShader y;
    public int z;
    public static final AtomicBoolean k0 = new AtomicBoolean();
    public static final kv3 l0 = new kv3("walletCardAssets", 10);
    public static final int[] o0 = {-16748837, -16747809, -16746781, -16745754, -16744728, -16743955, -16743183, -16742412, -16741643};
    public static final LruCache p0 = new LruCache(2);
    public final Paint b = new Paint(3);
    public final Paint c = new Paint(3);
    public final Paint d = new Paint(1);
    public final Matrix e = new Matrix();
    public final RectF f = new RectF(0.0f, 0.0f, 336.0f, 205.0f);
    public final RectF g = new RectF();
    public final RectF h = new RectF(-42.0f, -107.5f, 378.0f, 312.5f);
    public final float[] i = new float[152];
    public final float[] j = new float[152];
    public final float[] k = new float[152];
    public final float[] l = new float[152];
    public final float[] m = new float[76];
    public final float[] n = new float[76];
    public final int[] o = new int[76];
    private final Path p = new Path();
    private final Path s = new Path();
    private final Path t = new Path();
    private final Path u = new Path();
    public final Shader[] x = new Shader[2];
    public final int[] D = new int[2];
    public final Shader[] E = new Shader[2];
    public final SweepGradient[] F = new SweepGradient[2];
    public final boolean[] G = new boolean[2];
    public final int[][] H = new int[2];
    public final PorterDuffColorFilter[][] I = (PorterDuffColorFilter[][]) Array.newInstance(PorterDuffColorFilter.class, 2, 8);
    public final int[] J = {0, 0};
    public final int[] K = {0, 0};
    public final float[][] L = (float[][]) Array.newInstance(Float.TYPE, 22, 6);
    public final int[] N = new int[65];
    public final Bitmap[] O = new Bitmap[8];
    public final Bitmap[] P = new Bitmap[8];
    public float Y = 1.0f;
    public float b0 = 1.0f;
    public int g0 = -14456619;
    public int h0 = -14184457;

    public rxe(Context context, int i, int i2, Runnable runnable) {
        double d;
        int i3;
        boolean z;
        float f;
        int i4;
        double d2;
        float f2;
        int i5;
        float f3;
        int i6 = 3;
        boolean z2 = true;
        float f4 = 336.0f;
        float f5 = 205.0f;
        int i7 = 2;
        int i8 = 8;
        int i9 = 0;
        char c = 6;
        float f6 = 1.0f;
        this.a = runnable;
        this.R = context;
        int i10 = 0;
        while (i10 < 4) {
            if (i10 < i7) {
                f2 = 310.8f;
            } else {
                f2 = 25.2f;
            }
            int i11 = i9;
            if (i10 != 0 && i10 != i6) {
                i5 = i6;
                f3 = 179.63126f;
            } else {
                i5 = i6;
                f3 = 25.368736f;
            }
            char c2 = c;
            float f7 = f6;
            int i12 = i11;
            while (i12 <= 18) {
                double radians = Math.toRadians((i12 * 5) + ((i10 * 90) - 90));
                int i13 = i8;
                float cos = (float) Math.cos(radians);
                float sin = (float) Math.sin(radians);
                float[] fArr = this.i;
                int i14 = ((i10 * 19) + i12) << 1;
                fArr[i14] = w50.A(cos, 25.2f, f2, 336.0f);
                int i15 = i14 + 1;
                fArr[i15] = w50.A(25.368736f, sin, f3, 205.0f);
                float[] fArr2 = this.j;
                fArr2[i14] = cos;
                fArr2[i15] = sin;
                i12++;
                i8 = i13;
            }
            i10++;
            i9 = i11;
            i6 = i5;
            c = c2;
            f6 = f7;
            i7 = 2;
        }
        int i16 = i6;
        int i17 = i8;
        int i18 = i9;
        char c3 = c;
        float f8 = f6;
        float f9 = 336.0f - i2;
        this.M = new RectF(f9 - 48.0f, 74.0f, f9, 110.0f);
        if (m0 == null) {
            String[] strArr = {"finish_light", "finish_dark", "groove_along", "groove_across", "qr_brush_light", "qr_brush_dark", "grain"};
            m0 = new Bitmap[7];
            for (int i19 = i18; i19 < 7; i19++) {
                try {
                    InputStream open = context.getAssets().open("wallet_card_2d/" + strArr[i19] + ".webp");
                    m0[i19] = BitmapFactory.decodeStream(open);
                    Bitmap bitmap = m0[i19];
                    if (bitmap != null) {
                        bitmap.prepareToDraw();
                    }
                    if (open != null) {
                        open.close();
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        if (n0 == null) {
            int[] iArr = new int[2];
            iArr[1] = i17;
            iArr[i18] = 2;
            Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, iArr);
            int i20 = i18;
            for (int i21 = 2; i20 < i21; i21 = 2) {
                int i22 = i17;
                for (int i23 = i18; i23 < i22; i23++) {
                    try {
                        InputStream open2 = context.getAssets().open("wallet_card_2d/face_" + i20 + "_" + i23 + ".webp");
                        bitmapArr[i20][i23] = BitmapFactory.decodeStream(open2);
                        Bitmap bitmap2 = bitmapArr[i20][i23];
                        if (bitmap2 != null) {
                            bitmap2.prepareToDraw();
                        }
                        if (open2 != null) {
                            open2.close();
                        }
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                i20++;
                i17 = i22;
            }
            n0 = bitmapArr;
        }
        int[] iArr2 = new int[129];
        int[] iArr3 = new int[129];
        int i24 = i18;
        while (true) {
            d = 128.0d;
            i3 = 128;
            z = z2;
            if (i24 > 128) {
                break;
            }
            float f10 = f4;
            double d3 = ((i24 * 3.141592653589793d) * 2.0d) / 128.0d;
            iArr2[i24] = Color.argb(Math.round(((float) Math.pow(Math.pow(Math.sin(d3) / 0.64d, 2.0d) + 1.0d, -2.0d)) * 64.0f), 255, 255, 255);
            iArr3[i24] = Color.argb(Math.round(o(0.18f, 0.88f, (float) Math.abs(Math.cos(Math.atan2(Math.sin(d3) / 2.0d, Math.cos(d3))))) * 255.0f), 255, 255, 255);
            i24++;
            z2 = z ? 1 : 0;
            f4 = f10;
            f5 = f5;
        }
        float f11 = f4;
        float f12 = f5;
        this.v = new SweepGradient(168.0f, 102.5f, iArr2, (float[]) null);
        SweepGradient sweepGradient = new SweepGradient(168.0f, 102.5f, iArr3, (float[]) null);
        this.w = sweepGradient;
        if (m0[c3] != null) {
            Bitmap bitmap3 = m0[c3];
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
            f = 0.88f;
            this.e.setScale(f11 / m0[c3].getWidth(), f12 / m0[c3].getHeight());
            bitmapShader.setLocalMatrix(this.e);
            this.y = new ComposeShader(bitmapShader, sweepGradient, PorterDuff.Mode.DST_IN);
        } else {
            f = 0.88f;
        }
        int i25 = i18;
        while (i25 < 2) {
            if (m0[i25] != null) {
                Bitmap bitmap4 = m0[i25];
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap4, tileMode2, tileMode2);
                d2 = d;
                this.e.setScale(f11 / m0[i25].getWidth(), f12 / m0[i25].getHeight());
                bitmapShader2.setLocalMatrix(this.e);
                this.x[i25] = new ComposeShader(bitmapShader2, this.w, PorterDuff.Mode.DST_IN);
            } else {
                d2 = d;
            }
            int i26 = i25 + 2;
            if (m0[i26] != null) {
                Bitmap bitmap5 = m0[i26];
                Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader3 = new BitmapShader(bitmap5, tileMode3, tileMode3);
                this.e.setScale(f11 / m0[i26].getWidth(), f12 / m0[i26].getHeight());
                bitmapShader3.setLocalMatrix(this.e);
                int[] iArr4 = new int[129];
                int i27 = i18;
                while (i27 <= i3) {
                    double d4 = ((i27 * 3.141592653589793d) * 2.0d) / d2;
                    float abs = (float) Math.abs(Math.cos(Math.atan2(Math.sin(d4) / 2.0d, Math.cos(d4))));
                    float o = o(0.21814324f, 0.9293131f, abs);
                    float f13 = abs * abs;
                    if (i25 != 0) {
                        f13 = f8 - f13;
                    }
                    iArr4[i27] = a(o * f13, -1);
                    i27++;
                    i3 = 128;
                }
                this.F[i25] = new SweepGradient(168.0f, 102.5f, iArr4, (float[]) null);
                this.E[i25] = new ComposeShader(bitmapShader3, this.F[i25], PorterDuff.Mode.DST_IN);
            }
            i25++;
            d = d2;
            i3 = 128;
        }
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        this.d.setStyle(Paint.Style.STROKE);
        Random random = new Random(24560118926758988L);
        for (int i28 = i18; i28 < this.L.length; i28++) {
            float f14 = -1.0f;
            int i29 = i18;
            while (true) {
                if (i28 == 0) {
                    i4 = z ? 1 : 0;
                } else {
                    i4 = 32;
                }
                if (i29 < i4) {
                    float nextFloat = random.nextFloat() * f11;
                    float nextFloat2 = random.nextFloat() * f12;
                    float f15 = Float.MAX_VALUE;
                    for (int i30 = i18; i30 < i28; i30++) {
                        float abs2 = Math.abs(nextFloat - this.L[i30][i18]);
                        float abs3 = Math.abs(nextFloat2 - this.L[i30][z ? 1 : 0]);
                        float min = Math.min(abs2, f11 - abs2);
                        float min2 = Math.min(abs3, f12 - abs3);
                        f15 = Math.min(f15, (min2 * min2) + (min * min));
                    }
                    if (f15 > f14) {
                        float[] fArr3 = this.L[i28];
                        fArr3[i18] = nextFloat;
                        fArr3[z ? 1 : 0] = nextFloat2;
                        f14 = f15;
                    }
                    i29++;
                }
            }
            this.L[i28][2] = (((random.nextFloat() * 6.0f) + f8) * f11) / 512.0f;
            double nextFloat3 = random.nextFloat() * 3.141592653589793d * 2.0d;
            float f16 = g19.f(random, 0.45f, 0.05f);
            float sqrt = f8 / ((float) Math.sqrt((f16 * f16) + f8));
            this.L[i28][i16] = ((float) Math.cos(nextFloat3)) * f16 * sqrt;
            this.L[i28][4] = ((float) Math.sin(nextFloat3)) * f16 * sqrt;
            this.L[i28][5] = sqrt;
        }
        int[] iArr5 = new int[65];
        for (int i31 = i18; i31 <= 64; i31++) {
            iArr5[i31] = a((((float) Math.pow(Math.abs(Math.cos(((i31 * 3.141592653589793d) * 2.0d) / 64.0d)), 8.0d)) * f) + 0.12f, -1);
        }
        SweepGradient sweepGradient2 = new SweepGradient(this.M.centerX(), this.M.centerY(), iArr5, (float[]) null);
        this.d0 = sweepGradient2;
        if (m0[4] != null) {
            Bitmap bitmap6 = m0[4];
            Shader.TileMode tileMode4 = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader4 = new BitmapShader(bitmap6, tileMode4, tileMode4);
            this.e.setScale(this.M.width() / m0[4].getWidth(), this.M.height() / m0[4].getHeight());
            Matrix matrix = this.e;
            RectF rectF = this.M;
            matrix.postTranslate(rectF.left, rectF.top);
            bitmapShader4.setLocalMatrix(this.e);
            this.e0 = new ComposeShader(bitmapShader4, sweepGradient2, PorterDuff.Mode.DST_IN);
        }
        i(k(context, i));
        this.f0 = i;
        n(0.0f, 0.0f);
        j0 = z;
    }

    public static int a(float f, int i) {
        return gr2.p(i, Math.round(c(f) * 255.0f));
    }

    public static float c(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    public static int d(float f, float f2, float f3, int i, int i2) {
        float f4 = f3 * 255.0f;
        return Color.rgb(Math.min(255, Math.round((Color.red(i2) * f2) + (Color.red(i) * f) + f4)), Math.min(255, Math.round((Color.green(i2) * f2) + (Color.green(i) * f) + f4)), Math.min(255, Math.round((Color.blue(i2) * f2) + (Color.blue(i) * f) + f4)));
    }

    public static float j(int i) {
        float f = i / 255.0f;
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4d);
    }

    public static Bitmap[] k(Context context, int i) {
        String str;
        StringBuilder sb;
        int i2;
        String sb2;
        Integer valueOf = Integer.valueOf(i);
        LruCache lruCache = p0;
        Bitmap[] bitmapArr = (Bitmap[]) lruCache.get(valueOf);
        if (bitmapArr != null) {
            return bitmapArr;
        }
        if (i == 2131232851) {
            str = "qr";
        } else if (i == 2131232850) {
            str = "info";
        } else {
            po6.j(ayb.i(i, "Missing packaged wallet icon: "));
            return null;
        }
        Bitmap[] bitmapArr2 = new Bitmap[17];
        for (int i3 = 0; i3 < 17; i3++) {
            if (i3 == 0) {
                sb2 = "mask";
            } else {
                if (i3 <= 8) {
                    sb = new StringBuilder("light_");
                    i2 = i3 - 1;
                } else {
                    sb = new StringBuilder("dark_");
                    i2 = i3 - 9;
                }
                sb.append(i2);
                sb2 = sb.toString();
            }
            try {
                InputStream open = context.getAssets().open("wallet_card_2d/icon_" + str + "_" + sb2 + ".webp");
                Bitmap decodeStream = BitmapFactory.decodeStream(open);
                bitmapArr2[i3] = decodeStream;
                if (decodeStream != null) {
                    decodeStream.prepareToDraw();
                    if (open != null) {
                        open.close();
                    }
                } else {
                    throw new IllegalStateException("Invalid wallet icon texture");
                }
            } catch (IOException e) {
                bv3.e("Missing wallet icon texture", e);
                return null;
            }
        }
        lruCache.put(Integer.valueOf(i), bitmapArr2);
        return bitmapArr2;
    }

    public static float l(float f, float f2, float f3) {
        return kl4.z(f2, f, f3, f);
    }

    public static float o(float f, float f2, float f3) {
        float c = c((f3 - f) / (f2 - f));
        return ayb.B(c, 2.0f, 3.0f, c * c);
    }

    public final void b(Canvas canvas, Bitmap bitmap, RectF rectF, int i) {
        if (bitmap == null) {
            return;
        }
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
        paint.setAlpha(255);
    }

    public final void e(Canvas canvas, float[] fArr) {
        Path path;
        int i;
        float f;
        Canvas canvas2 = canvas;
        if (this.q != 0.0f) {
            if (Math.abs(Math.sin(Math.toRadians(this.S))) >= 0.009999999776482582d || Math.abs(Math.sin(Math.toRadians(this.T))) >= 0.009999999776482582d) {
                int a = jze.a(-16216082, fArr);
                int a2 = jze.a(-15291399, fArr);
                Paint paint = this.b;
                paint.setShader(null);
                paint.setAlpha(255);
                paint.setColor(d(0.82500005f, 0.0f, 0.0f, a, a2));
                this.p.rewind();
                Path path2 = this.p;
                float[] fArr2 = this.l;
                int i2 = 1;
                path2.moveTo(fArr2[0], fArr2[1]);
                int i3 = 1;
                while (true) {
                    path = this.p;
                    i = 76;
                    if (i3 >= 76) {
                        break;
                    }
                    int i4 = i3 << 1;
                    path.lineTo(fArr2[i4], fArr2[i4 + 1]);
                    i3++;
                }
                path.close();
                canvas2.drawPath(this.p, paint);
                Paint paint2 = this.d;
                paint2.setShader(null);
                paint2.setAlpha(255);
                float f2 = 0.6f;
                paint2.setStrokeWidth(this.q * 0.6f);
                int[] iArr = this.o;
                int length = iArr.length;
                int i5 = 0;
                while (i5 < length) {
                    int i6 = iArr[i5];
                    int i7 = i6 << i2;
                    int i8 = ((i6 + 1) % i) << i2;
                    float[] fArr3 = this.j;
                    float f3 = (fArr3[i7] + fArr3[i8]) * 0.5f;
                    int i9 = i7 + 1;
                    int i10 = i8 + 1;
                    float f4 = (fArr3[i9] + fArr3[i10]) * 0.5f;
                    float sqrt = 1.0f / ((float) Math.sqrt(sw2.i(f4, f4, f3 * f3, 0.0144f)));
                    float f5 = f3 * sqrt;
                    float f6 = f4 * sqrt;
                    if (this.r) {
                        f = -0.12f;
                    } else {
                        f = 0.12f;
                    }
                    float f7 = f * sqrt;
                    float f8 = f2;
                    float c = c((this.Y * f7) + (this.X * f6) + (this.W * f5));
                    float c2 = c((f7 * this.b0) + (f6 * this.a0) + (f5 * this.Z));
                    int i11 = i5;
                    float A = ayb.A(c, 0.38f, 0.36f, 1.5f);
                    float pow = ((float) Math.pow(c2, 24.0d)) * 0.1f * 1.5f;
                    int d = d(A, 0.089999996f, pow, a, a2);
                    paint.setColor(d);
                    paint2.setColor(d);
                    this.p.rewind();
                    Path path3 = this.p;
                    float[] fArr4 = this.k;
                    path3.moveTo(fArr4[i7], fArr4[i9]);
                    this.p.lineTo(fArr4[i8], fArr4[i10]);
                    this.p.lineTo(fArr2[i8], fArr2[i10]);
                    this.p.lineTo(fArr2[i7], fArr2[i9]);
                    this.p.close();
                    paint2.setStrokeWidth(this.q * f8);
                    canvas2.drawPath(this.p, paint);
                    canvas2.drawPath(this.p, paint2);
                    paint2.setColor(d(A * 0.75f, 0.067499995f, 0.75f * pow, a, a2));
                    paint2.setStrokeWidth(this.q * 0.7f);
                    canvas2.drawLine(fArr2[i7], fArr2[i9], fArr2[i8], fArr2[i10], paint2);
                    i5 = i11 + 1;
                    canvas2 = canvas;
                    f2 = f8;
                    i2 = 1;
                    i = 76;
                }
            }
        }
    }

    public final void f(Canvas canvas) {
        float f;
        int save = canvas.save();
        this.s.rewind();
        Path path = this.s;
        Path.Direction direction = Path.Direction.CW;
        RectF rectF = this.M;
        path.addRoundRect(rectF, 8.0f, 8.0f, direction);
        canvas.clipPath(this.s);
        SweepGradient sweepGradient = this.c0;
        Paint paint = this.b;
        paint.setShader(sweepGradient);
        canvas.drawRect(rectF, paint);
        paint.setShader(null);
        b(canvas, m0[4], rectF, 55);
        b(canvas, m0[5], rectF, 95);
        ComposeShader composeShader = this.e0;
        if (composeShader != null) {
            paint.setShader(composeShader);
            paint.setAlpha(95);
            canvas.drawRect(rectF, paint);
            paint.setShader(null);
            paint.setAlpha(255);
        }
        if (this.Q != null) {
            paint.setColorFilter(new PorterDuffColorFilter(-14405316, PorterDuff.Mode.SRC_IN));
            b(canvas, this.Q, rectF, Math.round(((((o(0.05f, 0.42f, -((float) Math.sin(Math.toRadians(this.S)))) * 0.65f) + 0.35f) * 0.495f) + 0.1f) * 255.0f));
            paint.setColorFilter(null);
            float f2 = (float) (((((this.V / 6.283185307179586d) % 1.0d) + 1.0d) % 1.0d) * 8.0d);
            int i = (int) f2;
            float f3 = f2 - i;
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    f = 1.0f - f3;
                } else {
                    f = f3;
                }
                int i3 = (i + i2) % 8;
                b(canvas, this.P[i3], rectF, Math.round(204.0f * f));
                b(canvas, this.O[i3], rectF, Math.round(f * 248.0f));
            }
        }
        float cos = ((float) Math.cos(this.V - 0.7d)) * 24.0f;
        float sin = ((float) Math.sin(this.V - 0.7d)) * 18.0f;
        LinearGradient linearGradient = new LinearGradient(rectF.centerX() - cos, rectF.centerY() - sin, rectF.centerX() + cos, rectF.centerY() + sin, new int[]{1812994342, 268435455, -1493172225}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint2 = this.d;
        paint2.setShader(linearGradient);
        paint2.setStrokeWidth(0.7f);
        RectF rectF2 = this.g;
        rectF2.set(rectF);
        rectF2.inset(0.35f, 0.35f);
        canvas.drawRoundRect(rectF2, 7.65f, 7.65f, paint2);
        canvas.restoreToCount(save);
    }

    public final void g(android.graphics.Canvas r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxe.g(android.graphics.Canvas, boolean):void");
    }

    public final void h(android.graphics.Canvas r35, float[] r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxe.h(android.graphics.Canvas, float[]):void");
    }

    public final void i(Bitmap[] bitmapArr) {
        this.Q = bitmapArr[0];
        System.arraycopy(bitmapArr, 1, this.O, 0, 8);
        System.arraycopy(bitmapArr, 9, this.P, 0, 8);
    }

    public final void m(int i) {
        if (i == this.f0) {
            return;
        }
        this.f0 = i;
        Bitmap[] bitmapArr = (Bitmap[]) p0.get(Integer.valueOf(i));
        if (bitmapArr != null) {
            i(bitmapArr);
            return;
        }
        l0.postRunnable(new hhe(this, i, (byte) 4));
    }

    public final void n(float f, float f2) {
        float f3;
        float f4;
        SweepGradient[] sweepGradientArr;
        if (this.i0 && this.S == f && this.T == f2) {
            return;
        }
        this.i0 = true;
        this.S = f;
        this.T = f2;
        double d = f;
        double radians = Math.toRadians(d);
        double radians2 = Math.toRadians(f2);
        float sin = (float) (Math.sin(radians2) * Math.cos(radians));
        float sin2 = (float) Math.sin(radians);
        float cos = (float) (Math.cos(radians2) * Math.cos(radians));
        this.W = (float) ((sin * 0.83d) + (Math.cos(radians2) * 0.175d));
        this.X = 0.83f * sin2;
        float sin3 = (float) ((cos * 0.83d) + (Math.sin(radians2) * (-0.175d)));
        this.Y = sin3;
        float f5 = this.W;
        float f6 = this.X;
        float f7 = sin3 * sin3;
        float sqrt = (float) Math.sqrt(f7 + (f6 * f6) + (f5 * f5));
        float f8 = this.W / sqrt;
        this.W = f8;
        float f9 = this.X / sqrt;
        this.X = f9;
        float f10 = this.Y / sqrt;
        this.Y = f10;
        this.Z = f8 + sin;
        this.a0 = f9 + sin2;
        float f11 = f10 + cos;
        this.b0 = f11;
        float f12 = f11 * f11;
        float sqrt2 = (float) Math.sqrt(f12 + (f4 * f4) + (f3 * f3));
        this.Z /= sqrt2;
        this.a0 /= sqrt2;
        this.b0 /= sqrt2;
        this.U = (float) Math.toRadians(((f2 * 2.0f) + 1.72d) - (d * 1.25d));
        float f13 = (this.a0 * 4.0f) + ((this.Z - 0.103713065f) * (-2.0f));
        this.V = f13;
        Matrix matrix = this.e;
        matrix.setRotate((float) Math.toDegrees(f13), 168.0f, 102.5f);
        this.v.setLocalMatrix(matrix);
        this.w.setLocalMatrix(matrix);
        for (SweepGradient sweepGradient : this.F) {
            if (sweepGradient != null) {
                sweepGradient.setLocalMatrix(matrix);
            }
        }
        float cos2 = (float) Math.cos(radians);
        float sin4 = (float) Math.sin(radians);
        float cos3 = (float) Math.cos(radians2);
        float f14 = -((float) Math.sin(radians2));
        float f15 = (f14 * cos) + ((-cos3) * sin);
        float f16 = xr1.f(sin4, cos3, cos, (((-sin4) * f14) * sin) - (cos2 * sin2));
        float y = w50.y(cos2, cos3, cos, ((f14 * cos2) * sin) - (sin4 * sin2));
        double d2 = f16;
        double d3 = y;
        float c = c((((((float) Math.pow(Math.max(0.0d, (d3 * 0.68d) + ((0.12d * d2) + (f15 * 0.72d))), 31.15d)) * 0.7832f) + ((((float) Math.pow(Math.max(0.0d, (d3 * 0.72d) + ((0.46d * d2) + ((-f15) * 0.52d))), 16.55d)) * 2.5191f) + ((((float) Math.pow(Math.max(0.0d, (0.571d * d3) + (d2 * 0.821d)), 4.65d)) * 0.1133f) + ((((float) Math.pow(Math.max(0.0d, (0.9757d * d3) + (0.2191d * d2)), 3.365d)) * 0.2556f) + l(0.061f, 0.356f, o(-0.45f, 0.72f, f16)))))) - 0.12f) / 1.8f);
        float l = l(0.25f, 2.2f, c);
        float l2 = l(0.9f, 1.2f, c) * 0.35f;
        int i = 0;
        while (true) {
            int[] iArr = this.N;
            if (i < iArr.length) {
                double abs = Math.abs(Math.cos(((i * 3.141592653589793d) * 2.0d) / 64.0d));
                double d4 = abs * 0.65d * abs;
                double c2 = ((c(this.Y) * 0.35d) + 0.65d) * ((Math.pow(abs, 22.0d) * 13.0d) + d4 + (((0.4d * abs * abs) + 0.72d) * l)) * 6.0d;
                float l3 = l(l2, 1.0f, (float) Math.pow(c2 / (1.0d + c2), 0.9545454545454545d));
                iArr[i] = Color.rgb(Math.round(0.992f * l3 * 255.0f), Math.round(0.996f * l3 * 255.0f), Math.round(l3 * 255.0f));
                i++;
            } else {
                RectF rectF = this.M;
                this.c0 = new SweepGradient(rectF.centerX(), rectF.centerY(), iArr, (float[]) null);
                matrix.setRotate((float) Math.toDegrees(this.V), rectF.centerX(), rectF.centerY());
                this.c0.setLocalMatrix(matrix);
                this.d0.setLocalMatrix(matrix);
                return;
            }
        }
    }
}
