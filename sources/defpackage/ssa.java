package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ssa {
    public final d7c a;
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
    public final int f = zsb.A8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public ssa(int i) {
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
        paint.setStrokeWidth(gl.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(gl.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new d7c(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new rsa(this));
        }
    }

    public static Bitmap a(boolean z) {
        int M;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(gl.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            M = gl.M(20.0f);
        } else {
            M = gl.M(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(M, gl.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = gl.O(2.0f) * 2.0f;
        float f = (-gl.O(0.57f)) * 2.0f;
        float O2 = gl.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M2 = gl.M(5.0f);
        float M3 = gl.M(5.0f);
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
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) vo8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) vo8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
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
            paint2.setStrokeWidth(gl.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(gl.M(15.0f), gl.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        rsa rsaVar;
        float f;
        float f2;
        if (view != null && canvas != null && mb6.e(32)) {
            c();
            short s2 = this.i;
            d7c d7cVar = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (d7cVar != null) {
                int min = Math.min((int) s2, arrayList.size());
                int M = gl.M(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    rsa rsaVar2 = (rsa) arrayList.get(i3);
                    float f3 = rsaVar2.a;
                    float f4 = rsaVar2.b;
                    if (rsaVar2.j == 0) {
                        f = M / 2.0f;
                        f2 = M;
                    } else {
                        f = (M / 2.0f) * rsaVar2.i;
                        f2 = 0.0f;
                    }
                    d7cVar.s(i3, yn2.o(this.n, (int) (rsaVar2.f * 255.0f)));
                    d7c.d((float[]) d7cVar.c, i3, f3 - f, f4 - f, f3 + f, f4 + f);
                    float f5 = M;
                    d7c.d((float[]) d7cVar.d, i3, f2, 0.0f, f2 + f5, f5);
                }
                t4.b(canvas, d7cVar, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    rsa rsaVar3 = (rsa) arrayList.get(i4);
                    int i5 = rsaVar3.j;
                    ssa ssaVar = rsaVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = ssaVar.j;
                        Paint paint = ssaVar.e;
                        if (bitmap == null) {
                            ssaVar.j = a(false);
                        }
                        paint.setAlpha((int) (rsaVar3.f * 255.0f));
                        canvas.save();
                        float f6 = rsaVar3.i;
                        canvas.scale(f6, f6, rsaVar3.a, rsaVar3.b);
                        canvas.drawBitmap(ssaVar.j, rsaVar3.a, rsaVar3.b, paint);
                        canvas.restore();
                    } else {
                        ssaVar.c.setAlpha((int) (rsaVar3.f * 255.0f));
                        canvas.drawPoint(rsaVar3.a, rsaVar3.b, ssaVar.c);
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
                            int i8 = gl.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * rw6.y(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                rsaVar = (rsa) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                rsaVar = new rsa(this);
                            }
                            rsaVar.a = nextFloat2;
                            rsaVar.b = f7;
                            rsaVar.c = cos;
                            rsaVar.d = sin;
                            rsaVar.f = 0.0f;
                            rsaVar.h = 0.0f;
                            rsaVar.i = secureRandom.nextFloat() * 1.2f;
                            rsaVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                rsaVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                rsaVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            rsaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(rsaVar);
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
                rsa rsaVar4 = (rsa) arrayList.get(i2);
                float f8 = rsaVar4.h;
                float f9 = rsaVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(rsaVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            rsaVar4.f = gl.G.getInterpolation(f8 / 200.0f);
                        } else {
                            rsaVar4.f = 1.0f - gl.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        rsaVar4.f = gl.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            rsaVar4.f = gl.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = rsaVar4.a;
                    float f12 = rsaVar4.c;
                    float f13 = rsaVar4.e;
                    float f14 = (float) min2;
                    rsaVar4.a = rw6.d(f12 * f13, f14, 500.0f, f11);
                    rsaVar4.b = (((rsaVar4.d * f13) * f14) / 500.0f) + rsaVar4.b;
                    rsaVar4.h += f14;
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
            i = zsb.w0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
