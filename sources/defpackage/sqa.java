package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class sqa {
    public final e5c a;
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
    public final int f = brb.A8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public sqa(int i) {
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
        paint.setStrokeWidth(hm.L(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(hm.L(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new e5c(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new rqa(this));
        }
    }

    public static Bitmap a(boolean z) {
        int L;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(hm.L(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            L = hm.L(20.0f);
        } else {
            L = hm.L(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(L, hm.L(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float N = hm.N(2.0f) * 2.0f;
        float f = (-hm.N(0.57f)) * 2.0f;
        float N2 = hm.N(1.55f) * 2.0f;
        float f2 = 5.0f;
        float L2 = hm.L(5.0f);
        float L3 = hm.L(5.0f);
        float f3 = -1.5707964f;
        int i = 0;
        while (i < 6) {
            double d = f3;
            float f4 = f2;
            float f5 = f3;
            float cos = ((float) Math.cos(d)) * N;
            Bitmap bitmap = createBitmap;
            float sin = ((float) Math.sin(d)) * N;
            float f6 = cos * 0.66f;
            float f7 = 0.66f * sin;
            canvas.drawLine(L2, L3, cos + L2, sin + L3, paint);
            float f8 = L2;
            float f9 = L3;
            double d2 = (float) (d - 1.5707963267948966d);
            double d3 = f;
            double d4 = N2;
            float f10 = f8 + f6;
            float f11 = f9 + f7;
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) um8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) um8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
            f3 = f5 + 1.0471976f;
            i++;
            L3 = f9;
            f2 = f4;
            createBitmap = bitmap;
            L2 = f8;
        }
        Bitmap bitmap2 = createBitmap;
        float f12 = f2;
        if (z) {
            Paint paint2 = new Paint(1);
            paint2.setStrokeWidth(hm.L(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(hm.L(15.0f), hm.L(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        rqa rqaVar;
        float f;
        float f2;
        if (view != null && canvas != null && ga6.e(32)) {
            c();
            short s2 = this.i;
            e5c e5cVar = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (e5cVar != null) {
                int min = Math.min((int) s2, arrayList.size());
                int L = hm.L(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    rqa rqaVar2 = (rqa) arrayList.get(i3);
                    float f3 = rqaVar2.a;
                    float f4 = rqaVar2.b;
                    if (rqaVar2.j == 0) {
                        f = L / 2.0f;
                        f2 = L;
                    } else {
                        f = (L / 2.0f) * rqaVar2.i;
                        f2 = 0.0f;
                    }
                    e5cVar.s(i3, co2.p(this.n, (int) (rqaVar2.f * 255.0f)));
                    e5c.d((float[]) e5cVar.c, i3, f3 - f, f4 - f, f3 + f, f4 + f);
                    float f5 = L;
                    e5c.d((float[]) e5cVar.d, i3, f2, 0.0f, f2 + f5, f5);
                }
                t4.b(canvas, e5cVar, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    rqa rqaVar3 = (rqa) arrayList.get(i4);
                    int i5 = rqaVar3.j;
                    sqa sqaVar = rqaVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = sqaVar.j;
                        Paint paint = sqaVar.e;
                        if (bitmap == null) {
                            sqaVar.j = a(false);
                        }
                        paint.setAlpha((int) (rqaVar3.f * 255.0f));
                        canvas.save();
                        float f6 = rqaVar3.i;
                        canvas.scale(f6, f6, rqaVar3.a, rqaVar3.b);
                        canvas.drawBitmap(sqaVar.j, rqaVar3.a, rqaVar3.b, paint);
                        canvas.restore();
                    } else {
                        sqaVar.c.setAlpha((int) (rqaVar3.f * 255.0f));
                        canvas.drawPoint(rqaVar3.a, rqaVar3.b, sqaVar.c);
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
                            int i8 = hm.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * ow6.x(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                rqaVar = (rqa) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                rqaVar = new rqa(this);
                            }
                            rqaVar.a = nextFloat2;
                            rqaVar.b = f7;
                            rqaVar.c = cos;
                            rqaVar.d = sin;
                            rqaVar.f = 0.0f;
                            rqaVar.h = 0.0f;
                            rqaVar.i = secureRandom.nextFloat() * 1.2f;
                            rqaVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                rqaVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                rqaVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            rqaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(rqaVar);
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
                rqa rqaVar4 = (rqa) arrayList.get(i2);
                float f8 = rqaVar4.h;
                float f9 = rqaVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(rqaVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            rqaVar4.f = hm.G.getInterpolation(f8 / 200.0f);
                        } else {
                            rqaVar4.f = 1.0f - hm.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        rqaVar4.f = hm.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            rqaVar4.f = hm.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = rqaVar4.a;
                    float f12 = rqaVar4.c;
                    float f13 = rqaVar4.e;
                    float f14 = (float) min2;
                    rqaVar4.a = ow6.d(f12 * f13, f14, 500.0f, f11);
                    rqaVar4.b = (((rqaVar4.d * f13) * f14) / 500.0f) + rqaVar4.b;
                    rqaVar4.h += f14;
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
            i = brb.w0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
