package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class i6b {
    public final rlc a;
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
    public final int f = d7c.u8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public i6b(int i) {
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
        paint.setStrokeWidth(cn.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(cn.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new rlc(s);
            this.b = t4.a(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new h6b(this));
        }
    }

    public static Bitmap a(boolean z) {
        int M;
        Paint paint = new Paint(1);
        paint.setStrokeWidth(cn.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        if (z) {
            M = cn.M(20.0f);
        } else {
            M = cn.M(10.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(M, cn.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = cn.O(2.0f) * 2.0f;
        float f = (-cn.O(0.57f)) * 2.0f;
        float O2 = cn.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M2 = cn.M(5.0f);
        float M3 = cn.M(5.0f);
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
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) k09.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) k09.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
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
            paint2.setStrokeWidth(cn.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(cn.M(15.0f), cn.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        int i;
        short s;
        float nextFloat;
        h6b h6bVar;
        float f;
        float f2;
        if (view != null && canvas != null && ml6.e(32)) {
            c();
            short s2 = this.i;
            rlc rlcVar = this.a;
            int i2 = 0;
            ArrayList arrayList = this.l;
            if (rlcVar != null) {
                int min = Math.min((int) s2, arrayList.size());
                int M = cn.M(10.0f);
                for (int i3 = 0; i3 < min; i3++) {
                    h6b h6bVar2 = (h6b) arrayList.get(i3);
                    float f3 = h6bVar2.a;
                    float f4 = h6bVar2.b;
                    if (h6bVar2.j == 0) {
                        f = M / 2.0f;
                        f2 = M;
                    } else {
                        f = (M / 2.0f) * h6bVar2.i;
                        f2 = 0.0f;
                    }
                    rlcVar.t(i3, mr2.p(this.n, (int) (h6bVar2.f * 255.0f)));
                    rlc.d(f3 - f, f4 - f, f3 + f, f + f4, i3, (float[]) rlcVar.c);
                    float f5 = M;
                    rlc.d(f2, 0.0f, f2 + f5, f5, i3, (float[]) rlcVar.d);
                }
                t4.b(canvas, rlcVar, min, this.b);
            } else {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    h6b h6bVar3 = (h6b) arrayList.get(i4);
                    int i5 = h6bVar3.j;
                    i6b i6bVar = h6bVar3.k;
                    if (i5 != 0) {
                        Bitmap bitmap = i6bVar.j;
                        Paint paint = i6bVar.e;
                        if (bitmap == null) {
                            i6bVar.j = a(false);
                        }
                        paint.setAlpha((int) (h6bVar3.f * 255.0f));
                        canvas.save();
                        float f6 = h6bVar3.i;
                        canvas.scale(f6, f6, h6bVar3.a, h6bVar3.b);
                        canvas.drawBitmap(i6bVar.j, h6bVar3.a, h6bVar3.b, paint);
                        canvas.restore();
                    } else {
                        i6bVar.c.setAlpha((int) (h6bVar3.f * 255.0f));
                        canvas.drawPoint(h6bVar3.a, h6bVar3.b, i6bVar.c);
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
                            int i8 = cn.m;
                            float nextFloat2 = secureRandom.nextFloat() * view.getMeasuredWidth();
                            if (!z) {
                                nextFloat = (secureRandom.nextFloat() * jz6.z(20.0f, view.getMeasuredHeight(), i8)) + i8;
                            } else {
                                nextFloat = secureRandom.nextFloat() * view.getMeasuredHeight();
                            }
                            float f7 = nextFloat;
                            double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                            s = s2;
                            float cos = (float) Math.cos(nextInt);
                            float sin = (float) Math.sin(nextInt);
                            if (!arrayList2.isEmpty()) {
                                h6bVar = (h6b) arrayList2.get(0);
                                arrayList2.remove(0);
                            } else {
                                h6bVar = new h6b(this);
                            }
                            h6bVar.a = nextFloat2;
                            h6bVar.b = f7;
                            h6bVar.c = cos;
                            h6bVar.d = sin;
                            h6bVar.f = 0.0f;
                            h6bVar.h = 0.0f;
                            h6bVar.i = secureRandom.nextFloat() * 1.2f;
                            h6bVar.j = secureRandom.nextInt(2);
                            if (!z) {
                                h6bVar.g = secureRandom.nextInt(100) + 2000;
                            } else {
                                h6bVar.g = secureRandom.nextInt(2000) + 3000;
                            }
                            h6bVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                            arrayList.add(h6bVar);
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
                h6b h6bVar4 = (h6b) arrayList.get(i2);
                float f8 = h6bVar4.h;
                float f9 = h6bVar4.g;
                if (f8 >= f9) {
                    if (arrayList2.size() < i6) {
                        arrayList2.add(h6bVar4);
                    }
                    arrayList.remove(i2);
                    i2--;
                    size3--;
                } else {
                    int i9 = (f8 > 200.0f ? 1 : (f8 == 200.0f ? 0 : -1));
                    if (!z) {
                        if (i9 < 0) {
                            h6bVar4.f = cn.G.getInterpolation(f8 / 200.0f);
                        } else {
                            h6bVar4.f = 1.0f - cn.F.getInterpolation((f8 - 200.0f) / (f9 - 200.0f));
                        }
                    } else if (i9 < 0) {
                        h6bVar4.f = cn.G.getInterpolation(f8 / 200.0f);
                    } else {
                        float f10 = f9 - f8;
                        if (f10 < 2000.0f) {
                            h6bVar4.f = cn.F.getInterpolation(f10 / 2000.0f);
                        }
                    }
                    float f11 = h6bVar4.a;
                    float f12 = h6bVar4.c;
                    float f13 = h6bVar4.e;
                    float f14 = (float) min2;
                    h6bVar4.a = jz6.c(f12 * f13, f14, 500.0f, f11);
                    h6bVar4.b = (((h6bVar4.d * f13) * f14) / 500.0f) + h6bVar4.b;
                    h6bVar4.h += f14;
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
            i = d7c.v0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
