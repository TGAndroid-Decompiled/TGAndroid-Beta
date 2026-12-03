package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ota {
    public final a8c a;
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
    public final int f = wtb.A8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public ota(int i) {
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
        paint.setStrokeWidth(ol.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(ol.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new a8c(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new nta(this));
        }
    }

    public static Bitmap a(boolean z) {
        int M;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(ol.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            M = ol.M(20.0f);
        } else {
            M = ol.M(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(M, ol.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = ol.O(2.0f) * 2.0f;
        float f = (-ol.O(0.57f)) * 2.0f;
        float O2 = ol.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M2 = ol.M(5.0f);
        float M3 = ol.M(5.0f);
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
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) np8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) np8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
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
            paint2.setStrokeWidth(ol.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(ol.M(15.0f), ol.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        nta ntaVar;
        float f;
        float f2;
        if (view != null && canvas != null && fc6.e(32)) {
            c();
            short s2 = this.i;
            a8c a8cVar = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (a8cVar != null) {
                int min = Math.min((int) s2, arrayList.size());
                int M = ol.M(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    nta ntaVar2 = (nta) arrayList.get(i3);
                    float f3 = ntaVar2.a;
                    float f4 = ntaVar2.b;
                    if (ntaVar2.j == 0) {
                        f = M / 2.0f;
                        f2 = M;
                    } else {
                        f = (M / 2.0f) * ntaVar2.i;
                        f2 = 0.0f;
                    }
                    a8cVar.s(i3, lo2.o(this.n, (int) (ntaVar2.f * 255.0f)));
                    a8c.d((float[]) a8cVar.c, i3, f3 - f, f4 - f, f3 + f, f4 + f);
                    float f5 = M;
                    a8c.d((float[]) a8cVar.d, i3, f2, 0.0f, f2 + f5, f5);
                }
                t4.b(canvas, a8cVar, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    nta ntaVar3 = (nta) arrayList.get(i4);
                    int i5 = ntaVar3.j;
                    ota otaVar = ntaVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = otaVar.j;
                        Paint paint = otaVar.e;
                        if (bitmap == null) {
                            otaVar.j = a(false);
                        }
                        paint.setAlpha((int) (ntaVar3.f * 255.0f));
                        canvas.save();
                        float f6 = ntaVar3.i;
                        canvas.scale(f6, f6, ntaVar3.a, ntaVar3.b);
                        canvas.drawBitmap(otaVar.j, ntaVar3.a, ntaVar3.b, paint);
                        canvas.restore();
                    } else {
                        otaVar.c.setAlpha((int) (ntaVar3.f * 255.0f));
                        canvas.drawPoint(ntaVar3.a, ntaVar3.b, otaVar.c);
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
                            int i8 = ol.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * my6.x(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                ntaVar = (nta) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                ntaVar = new nta(this);
                            }
                            ntaVar.a = nextFloat2;
                            ntaVar.b = f7;
                            ntaVar.c = cos;
                            ntaVar.d = sin;
                            ntaVar.f = 0.0f;
                            ntaVar.h = 0.0f;
                            ntaVar.i = secureRandom.nextFloat() * 1.2f;
                            ntaVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                ntaVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                ntaVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            ntaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(ntaVar);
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
                nta ntaVar4 = (nta) arrayList.get(i2);
                float f8 = ntaVar4.h;
                float f9 = ntaVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(ntaVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            ntaVar4.f = ol.G.getInterpolation(f8 / 200.0f);
                        } else {
                            ntaVar4.f = 1.0f - ol.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        ntaVar4.f = ol.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            ntaVar4.f = ol.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = ntaVar4.a;
                    float f12 = ntaVar4.c;
                    float f13 = ntaVar4.e;
                    float f14 = (float) min2;
                    ntaVar4.a = my6.d(f12 * f13, f14, 500.0f, f11);
                    ntaVar4.b = (((ntaVar4.d * f13) * f14) / 500.0f) + ntaVar4.b;
                    ntaVar4.h += f14;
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
            i = wtb.w0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
