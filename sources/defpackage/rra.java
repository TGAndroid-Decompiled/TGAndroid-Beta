package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rra {
    public final b6c a;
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
    public final int f = xrb.A8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public rra(int i) {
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
        paint.setStrokeWidth(hl.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(hl.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new b6c(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new qra(this));
        }
    }

    public static Bitmap a(boolean z) {
        int M;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(hl.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            M = hl.M(20.0f);
        } else {
            M = hl.M(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(M, hl.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = hl.O(2.0f) * 2.0f;
        float f = (-hl.O(0.57f)) * 2.0f;
        float O2 = hl.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M2 = hl.M(5.0f);
        float M3 = hl.M(5.0f);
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
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) tn8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) tn8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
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
            paint2.setStrokeWidth(hl.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(hl.M(15.0f), hl.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        qra qraVar;
        float f;
        float f2;
        if (view != null && canvas != null && oa6.e(32)) {
            c();
            short s2 = this.i;
            b6c b6cVar = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (b6cVar != null) {
                int min = Math.min((int) s2, arrayList.size());
                int M = hl.M(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    qra qraVar2 = (qra) arrayList.get(i3);
                    float f3 = qraVar2.a;
                    float f4 = qraVar2.b;
                    if (qraVar2.j == 0) {
                        f = M / 2.0f;
                        f2 = M;
                    } else {
                        f = (M / 2.0f) * qraVar2.i;
                        f2 = 0.0f;
                    }
                    b6cVar.s(i3, fn2.o(this.n, (int) (qraVar2.f * 255.0f)));
                    b6c.d((float[]) b6cVar.c, i3, f3 - f, f4 - f, f3 + f, f4 + f);
                    float f5 = M;
                    b6c.d((float[]) b6cVar.d, i3, f2, 0.0f, f2 + f5, f5);
                }
                t4.b(canvas, b6cVar, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    qra qraVar3 = (qra) arrayList.get(i4);
                    int i5 = qraVar3.j;
                    rra rraVar = qraVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = rraVar.j;
                        Paint paint = rraVar.e;
                        if (bitmap == null) {
                            rraVar.j = a(false);
                        }
                        paint.setAlpha((int) (qraVar3.f * 255.0f));
                        canvas.save();
                        float f6 = qraVar3.i;
                        canvas.scale(f6, f6, qraVar3.a, qraVar3.b);
                        canvas.drawBitmap(rraVar.j, qraVar3.a, qraVar3.b, paint);
                        canvas.restore();
                    } else {
                        rraVar.c.setAlpha((int) (qraVar3.f * 255.0f));
                        canvas.drawPoint(qraVar3.a, qraVar3.b, rraVar.c);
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
                            int i8 = hl.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * uv6.y(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                qraVar = (qra) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                qraVar = new qra(this);
                            }
                            qraVar.a = nextFloat2;
                            qraVar.b = f7;
                            qraVar.c = cos;
                            qraVar.d = sin;
                            qraVar.f = 0.0f;
                            qraVar.h = 0.0f;
                            qraVar.i = secureRandom.nextFloat() * 1.2f;
                            qraVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                qraVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                qraVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            qraVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(qraVar);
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
                qra qraVar4 = (qra) arrayList.get(i2);
                float f8 = qraVar4.h;
                float f9 = qraVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(qraVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            qraVar4.f = hl.G.getInterpolation(f8 / 200.0f);
                        } else {
                            qraVar4.f = 1.0f - hl.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        qraVar4.f = hl.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            qraVar4.f = hl.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = qraVar4.a;
                    float f12 = qraVar4.c;
                    float f13 = qraVar4.e;
                    float f14 = (float) min2;
                    qraVar4.a = uv6.d(f12 * f13, f14, 500.0f, f11);
                    qraVar4.b = (((qraVar4.d * f13) * f14) / 500.0f) + qraVar4.b;
                    qraVar4.h += f14;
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
            i = xrb.w0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
