package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nza {
    public final bs6 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int g;
    public final boolean h;
    public final short i;
    public Bitmap j;
    public long k;
    public int n;
    public final Paint e = new Paint();
    public final int f = p0c.u8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public nza(int i) {
        short s;
        this.h = i;
        if (i == 0) {
            s = 100;
        } else {
            s = 300;
        }
        this.i = s;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(bm.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(bm.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new bs6(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new mza(this));
        }
    }

    public static Bitmap a(boolean z) {
        int M;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(bm.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            M = bm.M(20.0f);
        } else {
            M = bm.M(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(M, bm.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = bm.O(2.0f) * 2.0f;
        float f = (-bm.O(0.57f)) * 2.0f;
        float O2 = bm.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M2 = bm.M(5.0f);
        float M3 = bm.M(5.0f);
        float f3 = -1.5707964f;
        int i = 0;
        while (i < 6) {
            double d = f3;
            float f4 = f2;
            float f5 = f3;
            float cos = ((float) Math.cos(d)) * O;
            Bitmap bitmap = createBitmap;
            float sin = ((float) Math.sin(d)) * O;
            float f6 = cos * 0.66f;
            float f7 = 0.66f * sin;
            canvas.drawLine(M2, M3, cos + M2, sin + M3, paint);
            float f8 = M2;
            float f9 = M3;
            double d2 = (float) (d - 1.5707963267948966d);
            double d3 = f;
            double d4 = O2;
            float f10 = f8 + f6;
            float f11 = f9 + f7;
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) vu8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) vu8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
            f3 = f5 + 1.0471976f;
            i++;
            M3 = f9;
            f2 = f4;
            createBitmap = bitmap;
            M2 = f8;
        }
        Bitmap bitmap2 = createBitmap;
        float f12 = f2;
        if (z) {
            Paint paint2 = new Paint(1);
            paint2.setStrokeWidth(bm.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(bm.M(15.0f), bm.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        mza mzaVar;
        float f;
        float f2;
        if (view != null && canvas != null && nf6.e(32)) {
            c();
            short s2 = this.i;
            bs6 bs6Var = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (bs6Var != null) {
                int min = Math.min((int) s2, arrayList.size());
                int M = bm.M(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    mza mzaVar2 = (mza) arrayList.get(i3);
                    float f3 = mzaVar2.a;
                    float f4 = mzaVar2.b;
                    if (mzaVar2.j == 0) {
                        f = M / 2.0f;
                        f2 = M;
                    } else {
                        f = (M / 2.0f) * mzaVar2.i;
                        f2 = 0.0f;
                    }
                    bs6Var.v(i3, fp2.p(this.n, (int) (mzaVar2.f * 255.0f)));
                    bs6.d(f3 - f, f4 - f, f3 + f, f + f4, i3, (float[]) bs6Var.c);
                    float f5 = M;
                    bs6.d(f2, 0.0f, f2 + f5, f5, i3, (float[]) bs6Var.d);
                }
                t4.b(canvas, bs6Var, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    mza mzaVar3 = (mza) arrayList.get(i4);
                    int i5 = mzaVar3.j;
                    nza nzaVar = mzaVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = nzaVar.j;
                        Paint paint = nzaVar.e;
                        if (bitmap == null) {
                            nzaVar.j = a(false);
                        }
                        paint.setAlpha((int) (mzaVar3.f * 255.0f));
                        canvas.save();
                        float f6 = mzaVar3.i;
                        canvas.scale(f6, f6, mzaVar3.a, mzaVar3.b);
                        canvas.drawBitmap(nzaVar.j, mzaVar3.a, mzaVar3.b, paint);
                        canvas.restore();
                    } else {
                        nzaVar.c.setAlpha((int) (mzaVar3.f * 255.0f));
                        canvas.drawPoint(mzaVar3.a, mzaVar3.b, nzaVar.c);
                    }
                }
            }
            boolean z = this.h;
            if (!z) {
                i = 1;
            } else {
                i = 10;
            }
            int size2 = arrayList.size();
            int i6 = 40;
            ArrayList arrayList2 = this.m;
            if (size2 < s2) {
                int i7 = 0;
                while (i7 < i) {
                    if (arrayList.size() < s2) {
                        SecureRandom secureRandom = Utilities.b;
                        if (secureRandom.nextFloat() > 0.7f) {
                            int i8 = bm.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * j47.x(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                mzaVar = (mza) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                mzaVar = new mza(this);
                            }
                            mzaVar.a = nextFloat2;
                            mzaVar.b = f7;
                            mzaVar.c = cos;
                            mzaVar.d = sin;
                            mzaVar.f = 0.0f;
                            mzaVar.h = 0.0f;
                            mzaVar.i = secureRandom.nextFloat() * 1.2f;
                            mzaVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                mzaVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                mzaVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            mzaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(mzaVar);
                            i7++;
                            s2 = s;
                        }
                    }
                    s = s2;
                    i7++;
                    s2 = s;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            long min2 = Math.min(17L, currentTimeMillis - this.k);
            int size3 = arrayList.size();
            while (i2 < size3) {
                mza mzaVar4 = (mza) arrayList.get(i2);
                float f8 = mzaVar4.h;
                float f9 = mzaVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(mzaVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            mzaVar4.f = bm.G.getInterpolation(f8 / 200.0f);
                        } else {
                            mzaVar4.f = 1.0f - bm.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        mzaVar4.f = bm.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            mzaVar4.f = bm.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = mzaVar4.a;
                    float f12 = mzaVar4.c;
                    float f13 = mzaVar4.e;
                    float f14 = (float) min2;
                    mzaVar4.a = ho4.A(f12 * f13, f14, 500.0f, f11);
                    mzaVar4.b = (((mzaVar4.d * f13) * f14) / 500.0f) + mzaVar4.b;
                    mzaVar4.h += f14;
                }
                i2++;
                i6 = 40;
            }
            this.k = currentTimeMillis;
            view.invalidate();
        }
    }

    public final void c() {
        int i = this.g;
        if (i == 0) {
            i = p0c.v0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
