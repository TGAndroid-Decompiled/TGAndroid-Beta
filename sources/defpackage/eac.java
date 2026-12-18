package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class eac {
    public final sw6 a;
    public final zw6 b;
    public final float c;
    public final int d;
    public final LruCache e = new LruCache(12);
    public final LruCache f = new LruCache(96);
    public final HashMap g = new HashMap();
    public final long[] h = new long[4];

    public eac(sw6 sw6Var, zw6 zw6Var, float f) {
        this.a = sw6Var;
        this.b = zw6Var;
        this.c = f;
        this.d = Math.round(f * 256.0f);
    }

    public static boolean e(yw6 yw6Var, cxc cxcVar, l55 l55Var) {
        l55Var.b = cxcVar;
        fwb fwbVar = yw6Var.e;
        if (fwbVar != null && !fwb.h(fwbVar.c(l55Var))) {
            return false;
        }
        return true;
    }

    public static float[] f(float[] fArr, float[] fArr2, float f) {
        int i = 1;
        while (i < fArr2.length - 1 && fArr2[i] < f) {
            i++;
        }
        float f2 = fArr2[i];
        float f3 = fArr2[i - 1];
        float f4 = f2 - f3;
        float f5 = 0.0f;
        if (f4 > 0.0f) {
            f5 = (f - f3) / f4;
        }
        int i2 = i << 1;
        float f6 = fArr[i2 - 2];
        float z = nk4.z(fArr[i2], f6, f5, f6);
        float f7 = fArr[i2 - 1];
        return new float[]{z, nk4.z(fArr[i2 + 1], f7, f5, f7)};
    }

    public static int i(float f, int i) {
        if (f >= 1.0f) {
            return i;
        }
        return (i & 16777215) | (Math.round(Math.max(0.0f, f) * (i >>> 24)) << 24);
    }

    public final Path a(cxc cxcVar, float f, float f2, float f3, Path path) {
        ArrayList b = cxcVar.b();
        int size = b.size();
        float f4 = Float.MAX_VALUE;
        float f5 = -3.4028235E38f;
        float f6 = -3.4028235E38f;
        int i = 0;
        float f7 = Float.MAX_VALUE;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            float[] fArr = (float[]) obj;
            for (int i2 = 0; i2 < fArr.length; i2 += 2) {
                float f8 = (fArr[i2] * f) + f2;
                float f9 = (fArr[i2 + 1] * f) + f3;
                if (f8 < f4) {
                    f4 = f8;
                }
                if (f8 > f5) {
                    f5 = f8;
                }
                if (f9 < f7) {
                    f7 = f9;
                }
                if (f9 > f6) {
                    f6 = f9;
                }
            }
        }
        float f10 = this.c * 64.0f;
        float f11 = -f10;
        if (f5 >= f11 && f6 >= f11) {
            float f12 = this.d + f10;
            if (f4 <= f12 && f7 <= f12) {
                int size2 = b.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = b.get(i3);
                    i3++;
                    float[] fArr2 = (float[]) obj2;
                    if (fArr2.length >= 4) {
                        path.moveTo((fArr2[0] * f) + f2, (fArr2[1] * f) + f3);
                        for (int i4 = 2; i4 < fArr2.length; i4 += 2) {
                            path.lineTo((fArr2[i4] * f) + f2, (fArr2[i4 + 1] * f) + f3);
                        }
                    }
                }
                return path;
            }
            return null;
        }
        return null;
    }

    public final void b(Canvas canvas, cac cacVar, long j, long j2, int[] iArr) {
        int i;
        int i2;
        ArrayList arrayList;
        l55 l55Var;
        dxc dxcVar;
        eac eacVar = this;
        canvas.drawColor(eacVar.d());
        Object obj = new Object();
        obj.a = cacVar.d;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        if (cacVar.j != null) {
            ArrayList arrayList2 = eacVar.b.a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                ?? r1 = (yw6) arrayList2.get(i3);
                float f = cacVar.d;
                if (r1.f && f >= r1.c && f < r1.d) {
                    String str = r1.b;
                    if (str == null || (dxcVar = (dxc) cacVar.j.a.get(str)) == null) {
                        i3 = i4;
                    } else {
                        byte b4 = r1.a;
                        if (b4 == b3) {
                            l55 l55Var2 = obj;
                            arrayList = arrayList2;
                            i = size;
                            i2 = i4;
                            float c = cacVar.c(dxcVar.b);
                            float a = cacVar.a();
                            float b5 = cacVar.b();
                            HashMap hashMap = new HashMap();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = dxcVar.e;
                            int size2 = arrayList4.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                int i6 = i5 + 1;
                                cxc cxcVar = (cxc) arrayList4.get(i5);
                                if (cxcVar.c == 3) {
                                    l55 l55Var3 = l55Var2;
                                    if (e(r1, cxcVar, l55Var3)) {
                                        int i7 = i(r1.b("fill-opacity", l55Var3, 1.0f), r1.a("fill-color", l55Var3, -16777216));
                                        if ((i7 >>> 24) != 0) {
                                            Path path = (Path) hashMap.get(Integer.valueOf(i7));
                                            boolean z = path == null;
                                            if (z) {
                                                path = new Path();
                                            }
                                            Path path2 = path;
                                            float f2 = c;
                                            if (a(cxcVar, f2, a, b5, path2) != null && z) {
                                                hashMap.put(Integer.valueOf(i7), path2);
                                                arrayList3.add(Integer.valueOf(i7));
                                            }
                                            c = f2;
                                        }
                                    }
                                    i5 = i6;
                                    l55Var2 = l55Var3;
                                } else {
                                    c = c;
                                    i5 = i6;
                                }
                            }
                            eacVar = this;
                            l55Var = l55Var2;
                            Paint paint = new Paint(1);
                            paint.setStyle(Paint.Style.FILL);
                            int size3 = arrayList3.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                Object obj2 = arrayList3.get(i8);
                                i8++;
                                Integer num = (Integer) obj2;
                                paint.setColor(num.intValue());
                                canvas.drawPath((Path) hashMap.get(num), paint);
                            }
                        } else if (b4 == b2) {
                            byte b6 = b3;
                            float c2 = cacVar.c(dxcVar.b);
                            float a2 = cacVar.a();
                            float f3 = c2;
                            float b7 = cacVar.b();
                            obj.b = null;
                            String c3 = r1.c("line-cap", obj, "butt");
                            String c4 = r1.c("line-join", obj, "miter");
                            ?? r0 = (fwb) r1.g.get("line-dasharray");
                            Object c5 = r0 == 0 ? null : r0.c(obj);
                            HashMap hashMap2 = new HashMap();
                            arrayList = arrayList2;
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = dxcVar.e;
                            i = size;
                            int size4 = arrayList6.size();
                            float f4 = a2;
                            int i9 = 0;
                            while (i9 < size4) {
                                int i10 = i9 + 1;
                                cxc cxcVar2 = (cxc) arrayList6.get(i9);
                                ArrayList arrayList7 = arrayList6;
                                float f5 = b7;
                                byte b8 = b6;
                                if (cxcVar2.c != b8) {
                                    if (e(r1, cxcVar2, obj)) {
                                        int i11 = i(r1.b("line-opacity", obj, 1.0f), r1.a("line-color", obj, -16777216));
                                        float b9 = r1.b("line-width", obj, 1.0f);
                                        if ((i11 >>> 24) == 0) {
                                            hashMap2 = hashMap2;
                                            i4 = i4;
                                        } else if (b9 > 0.0f) {
                                            Object obj3 = r1;
                                            long floatToIntBits = (i11 << 32) | (Float.floatToIntBits(b9) & 4294967295L);
                                            Path path3 = (Path) hashMap2.get(Long.valueOf(floatToIntBits));
                                            boolean z2 = path3 == null;
                                            if (z2) {
                                                path3 = new Path();
                                            }
                                            float f6 = f3;
                                            Object obj4 = obj;
                                            int i12 = size4;
                                            int i13 = i4;
                                            float f7 = f4;
                                            HashMap hashMap3 = hashMap2;
                                            Path path4 = path3;
                                            f4 = f7;
                                            if (a(cxcVar2, f6, f7, f5, path4) != null && z2) {
                                                hashMap3.put(Long.valueOf(floatToIntBits), path4);
                                                arrayList5.add(Long.valueOf(floatToIntBits));
                                            }
                                            f3 = f6;
                                            r1 = obj3;
                                            hashMap2 = hashMap3;
                                            i4 = i13;
                                            obj = obj4;
                                            arrayList6 = arrayList7;
                                            i9 = i10;
                                            b7 = f5;
                                            size4 = i12;
                                            b6 = 1;
                                        }
                                    }
                                    arrayList6 = arrayList7;
                                    i9 = i10;
                                    b7 = f5;
                                    r1 = r1;
                                    obj = obj;
                                    b6 = 1;
                                } else {
                                    b6 = b8;
                                    hashMap2 = hashMap2;
                                    i4 = i4;
                                    obj = obj;
                                    arrayList6 = arrayList7;
                                    i9 = i10;
                                    b7 = f5;
                                }
                            }
                            l55 l55Var4 = obj;
                            i2 = i4;
                            float f8 = 1.0f;
                            HashMap hashMap4 = hashMap2;
                            eac eacVar2 = this;
                            Paint paint2 = new Paint(1);
                            paint2.setStyle(Paint.Style.STROKE);
                            paint2.setStrokeCap("round".equals(c3) ? Paint.Cap.ROUND : "square".equals(c3) ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
                            paint2.setStrokeJoin("round".equals(c4) ? Paint.Join.ROUND : "bevel".equals(c4) ? Paint.Join.BEVEL : Paint.Join.MITER);
                            int size5 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size5) {
                                Object obj5 = arrayList5.get(i14);
                                i14++;
                                Long l = (Long) obj5;
                                float intBitsToFloat = Float.intBitsToFloat((int) l.longValue()) * eacVar2.c;
                                paint2.setColor((int) (l.longValue() >>> 32));
                                paint2.setStrokeWidth(intBitsToFloat);
                                if (c5 instanceof List) {
                                    List list = (List) c5;
                                    if (list.size() >= 2) {
                                        int size6 = list.size() % 2 == 0 ? list.size() : list.size() << 1;
                                        float[] fArr = new float[size6];
                                        int i15 = 0;
                                        while (i15 < size6) {
                                            fArr[i15] = Math.max(0.5f, fwb.f(list.get(i15 % list.size()), f8) * intBitsToFloat);
                                            i15++;
                                            f8 = 1.0f;
                                        }
                                        paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                                        canvas.drawPath((Path) hashMap4.get(l), paint2);
                                        f8 = 1.0f;
                                        eacVar2 = this;
                                    }
                                }
                                paint2.setPathEffect(null);
                                canvas.drawPath((Path) hashMap4.get(l), paint2);
                                f8 = 1.0f;
                                eacVar2 = this;
                            }
                            eacVar = this;
                            l55Var = l55Var4;
                        } else if (b4 == b) {
                            float f9 = eacVar.c;
                            float c6 = cacVar.c(dxcVar.b);
                            float a3 = cacVar.a();
                            float b10 = cacVar.b();
                            Paint paint3 = new Paint(b3);
                            Paint paint4 = new Paint(b3);
                            paint4.setStyle(Paint.Style.STROKE);
                            ArrayList arrayList8 = dxcVar.e;
                            int size7 = arrayList8.size();
                            int i16 = 0;
                            while (i16 < size7) {
                                Object obj6 = arrayList8.get(i16);
                                i16++;
                                ArrayList arrayList9 = arrayList8;
                                cxc cxcVar3 = (cxc) obj6;
                                float f10 = f9;
                                if (cxcVar3.c == b3 && e(r1, cxcVar3, obj)) {
                                    byte b11 = b3;
                                    float b12 = r1.b("circle-radius", obj, 5.0f) * f10;
                                    float b13 = r1.b("circle-stroke-width", obj, 0.0f) * f10;
                                    int i17 = size7;
                                    float f11 = c6;
                                    paint3.setColor(i(r1.b("circle-opacity", obj, 1.0f), r1.a("circle-color", obj, -16777216)));
                                    paint4.setColor(r1.a("circle-stroke-color", obj, -16777216));
                                    paint4.setStrokeWidth(b13);
                                    ArrayList b14 = cxcVar3.b();
                                    int size8 = b14.size();
                                    int i18 = 0;
                                    while (i18 < size8) {
                                        Object obj7 = b14.get(i18);
                                        int i19 = i18 + 1;
                                        float[] fArr2 = (float[]) obj7;
                                        ArrayList arrayList10 = b14;
                                        float f12 = (fArr2[0] * f11) + a3;
                                        int i20 = size8;
                                        float f13 = (fArr2[b11] * f11) + b10;
                                        float f14 = (-b12) - b13;
                                        if (f12 >= f14 && f13 >= f14) {
                                            float f15 = eacVar.d + b12 + b13;
                                            if (f12 <= f15 && f13 <= f15) {
                                                canvas.drawCircle(f12, f13, b12, paint3);
                                                if (b13 > 0.0f) {
                                                    canvas.drawCircle(f12, f13, (b13 / 2.0f) + b12, paint4);
                                                }
                                            }
                                        }
                                        i18 = i19;
                                        size8 = i20;
                                        b14 = arrayList10;
                                    }
                                    f9 = f10;
                                    arrayList8 = arrayList9;
                                    b3 = b11;
                                    size7 = i17;
                                    c6 = f11;
                                } else {
                                    f9 = f10;
                                    arrayList8 = arrayList9;
                                }
                            }
                        }
                        obj = l55Var;
                        arrayList2 = arrayList;
                        i3 = i2;
                        size = i;
                        b = 3;
                        b2 = 2;
                        b3 = 1;
                    }
                }
                arrayList = arrayList2;
                i = size;
                i2 = i4;
                l55Var = obj;
                obj = l55Var;
                arrayList2 = arrayList;
                i3 = i2;
                size = i;
                b = 3;
                b2 = 2;
                b3 = 1;
            }
        }
        long nanoTime = System.nanoTime();
        eacVar.c(canvas, cacVar, iArr);
        long nanoTime2 = System.nanoTime();
        synchronized (eacVar.h) {
            long[] jArr = eacVar.h;
            jArr[0] = jArr[0] + 1;
            jArr[1] = (j2 - j) + jArr[1];
            jArr[2] = (nanoTime - j2) + jArr[2];
            jArr[3] = (nanoTime2 - nanoTime) + jArr[3];
        }
    }

    public final void c(android.graphics.Canvas r64, defpackage.cac r65, int[] r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eac.c(android.graphics.Canvas, cac, int[]):void");
    }

    public final int d() {
        ?? obj = new Object();
        ArrayList arrayList = this.b.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            yw6 yw6Var = (yw6) obj2;
            if (yw6Var.a == 0 && yw6Var.f) {
                return yw6Var.a("background-color", obj, -1);
            }
        }
        return -1;
    }

    public final Bitmap g(int i, int i2, int i3) {
        long nanoTime = System.nanoTime();
        cac cacVar = new cac(this, i, i2, i3);
        cacVar.j = h(cacVar.e, cacVar.f, cacVar.g);
        long nanoTime2 = System.nanoTime();
        int i4 = this.d;
        Bitmap createBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
        b(new Canvas(createBitmap), cacVar, nanoTime, nanoTime2, null);
        return createBitmap;
    }

    public final exc h(int i, int i2, int i3) {
        Object obj;
        exc a;
        long j = (i << 58) | (i2 << 29) | i3;
        synchronized (this.g) {
            obj = this.g.get(Long.valueOf(j));
            if (obj == null) {
                HashMap hashMap = this.g;
                Long valueOf = Long.valueOf(j);
                Object obj2 = new Object();
                hashMap.put(valueOf, obj2);
                obj = obj2;
            }
        }
        try {
            synchronized (obj) {
                exc excVar = (exc) this.e.get(Long.valueOf(j));
                exc excVar2 = null;
                if (excVar != null) {
                    if (excVar.a.isEmpty()) {
                        excVar = null;
                    }
                    synchronized (this.g) {
                        this.g.remove(Long.valueOf(j));
                    }
                    return excVar;
                }
                byte[] p = this.a.p(i, i2, i3);
                if (p == null) {
                    a = new exc();
                } else {
                    a = exc.a(p);
                }
                this.e.put(Long.valueOf(j), a);
                if (!a.a.isEmpty()) {
                    excVar2 = a;
                }
                synchronized (this.g) {
                    this.g.remove(Long.valueOf(j));
                }
                return excVar2;
            }
        } catch (Throwable th) {
            synchronized (this.g) {
                this.g.remove(Long.valueOf(j));
                throw th;
            }
        }
    }
}
