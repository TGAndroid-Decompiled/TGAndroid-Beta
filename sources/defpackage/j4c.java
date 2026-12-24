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
public final class j4c {
    public final bs6 a;
    public final hs6 b;
    public final float c;
    public final int d;
    public final LruCache e = new LruCache(12);
    public final LruCache f = new LruCache(96);
    public final HashMap g = new HashMap();
    public final long[] h = new long[4];

    public j4c(bs6 bs6Var, hs6 hs6Var, float f) {
        this.a = bs6Var;
        this.b = hs6Var;
        this.c = f;
        this.d = Math.round(f * 256.0f);
    }

    public static boolean e(gs6 gs6Var, grc grcVar, r15 r15Var) {
        r15Var.b = grcVar;
        mqb mqbVar = gs6Var.e;
        if (mqbVar != null && !mqb.h(mqbVar.c(r15Var))) {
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
        float z = ho4.z(fArr[i2], f6, f5, f6);
        float f7 = fArr[i2 - 1];
        return new float[]{z, ho4.z(fArr[i2 + 1], f7, f5, f7)};
    }

    public static int i(float f, int i) {
        if (f >= 1.0f) {
            return i;
        }
        return (i & 16777215) | (Math.round(Math.max(0.0f, f) * (i >>> 24)) << 24);
    }

    public final Path a(grc grcVar, float f, float f2, float f3, Path path) {
        ArrayList b = grcVar.b();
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

    public final void b(Canvas canvas, h4c h4cVar, long j, long j2, int[] iArr) {
        int i;
        int i2;
        ArrayList arrayList;
        r15 r15Var;
        hrc hrcVar;
        boolean z;
        Object c;
        Paint.Cap cap;
        Paint.Join join;
        int size;
        boolean z2;
        j4c j4cVar = this;
        canvas.drawColor(j4cVar.d());
        Object obj = new Object();
        obj.a = h4cVar.d;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        if (h4cVar.j != null) {
            ArrayList arrayList2 = j4cVar.b.a;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                ?? r1 = (gs6) arrayList2.get(i3);
                float f = h4cVar.d;
                if (r1.f && f >= r1.c && f < r1.d) {
                    String str = r1.b;
                    if (str == null || (hrcVar = (hrc) h4cVar.j.a.get(str)) == null) {
                        i3 = i4;
                    } else {
                        byte b4 = r1.a;
                        if (b4 != b3) {
                            if (b4 != b2) {
                                if (b4 == b) {
                                    float f2 = j4cVar.c;
                                    float c2 = h4cVar.c(hrcVar.b);
                                    float a = h4cVar.a();
                                    float b5 = h4cVar.b();
                                    Paint paint = new Paint(b3);
                                    Paint paint2 = new Paint(b3);
                                    paint2.setStyle(Paint.Style.STROKE);
                                    ArrayList arrayList3 = hrcVar.e;
                                    int size3 = arrayList3.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        Object obj2 = arrayList3.get(i5);
                                        i5++;
                                        ArrayList arrayList4 = arrayList3;
                                        grc grcVar = (grc) obj2;
                                        float f3 = f2;
                                        if (grcVar.c == b3 && e(r1, grcVar, obj)) {
                                            byte b6 = b3;
                                            float b7 = r1.b("circle-radius", obj, 5.0f) * f3;
                                            float b8 = r1.b("circle-stroke-width", obj, 0.0f) * f3;
                                            int i6 = size3;
                                            float f4 = c2;
                                            paint.setColor(i(r1.b("circle-opacity", obj, 1.0f), r1.a("circle-color", obj, -16777216)));
                                            paint2.setColor(r1.a("circle-stroke-color", obj, -16777216));
                                            paint2.setStrokeWidth(b8);
                                            ArrayList b9 = grcVar.b();
                                            int size4 = b9.size();
                                            int i7 = 0;
                                            while (i7 < size4) {
                                                Object obj3 = b9.get(i7);
                                                int i8 = i7 + 1;
                                                float[] fArr = (float[]) obj3;
                                                ArrayList arrayList5 = b9;
                                                float f5 = (fArr[0] * f4) + a;
                                                int i9 = size4;
                                                float f6 = (fArr[b6] * f4) + b5;
                                                float f7 = (-b7) - b8;
                                                if (f5 >= f7 && f6 >= f7) {
                                                    float f8 = j4cVar.d + b7 + b8;
                                                    if (f5 <= f8 && f6 <= f8) {
                                                        canvas.drawCircle(f5, f6, b7, paint);
                                                        if (b8 > 0.0f) {
                                                            canvas.drawCircle(f5, f6, (b8 / 2.0f) + b7, paint2);
                                                        }
                                                    }
                                                }
                                                i7 = i8;
                                                size4 = i9;
                                                b9 = arrayList5;
                                            }
                                            f2 = f3;
                                            arrayList3 = arrayList4;
                                            b3 = b6;
                                            size3 = i6;
                                            c2 = f4;
                                        } else {
                                            f2 = f3;
                                            arrayList3 = arrayList4;
                                        }
                                    }
                                }
                            } else {
                                byte b10 = b3;
                                float c3 = h4cVar.c(hrcVar.b);
                                float a2 = h4cVar.a();
                                float f9 = c3;
                                float b11 = h4cVar.b();
                                obj.b = null;
                                String c4 = r1.c("line-cap", obj, "butt");
                                String c5 = r1.c("line-join", obj, "miter");
                                ?? r0 = (mqb) r1.g.get("line-dasharray");
                                if (r0 == 0) {
                                    c = null;
                                } else {
                                    c = r0.c(obj);
                                }
                                HashMap hashMap = new HashMap();
                                arrayList = arrayList2;
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = hrcVar.e;
                                i = size2;
                                int size5 = arrayList7.size();
                                float f10 = a2;
                                int i10 = 0;
                                while (i10 < size5) {
                                    int i11 = i10 + 1;
                                    grc grcVar2 = (grc) arrayList7.get(i10);
                                    ArrayList arrayList8 = arrayList7;
                                    float f11 = b11;
                                    byte b12 = b10;
                                    if (grcVar2.c != b12) {
                                        if (e(r1, grcVar2, obj)) {
                                            int i12 = i(r1.b("line-opacity", obj, 1.0f), r1.a("line-color", obj, -16777216));
                                            float b13 = r1.b("line-width", obj, 1.0f);
                                            if ((i12 >>> 24) != 0) {
                                                if (b13 > 0.0f) {
                                                    Object obj4 = r1;
                                                    long floatToIntBits = (i12 << 32) | (Float.floatToIntBits(b13) & 4294967295L);
                                                    Path path = (Path) hashMap.get(Long.valueOf(floatToIntBits));
                                                    if (path == null) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (z2) {
                                                        path = new Path();
                                                    }
                                                    float f12 = f9;
                                                    Object obj5 = obj;
                                                    int i13 = size5;
                                                    int i14 = i4;
                                                    float f13 = f10;
                                                    HashMap hashMap2 = hashMap;
                                                    Path path2 = path;
                                                    f10 = f13;
                                                    if (a(grcVar2, f12, f13, f11, path2) != null && z2) {
                                                        hashMap2.put(Long.valueOf(floatToIntBits), path2);
                                                        arrayList6.add(Long.valueOf(floatToIntBits));
                                                    }
                                                    f9 = f12;
                                                    r1 = obj4;
                                                    hashMap = hashMap2;
                                                    i4 = i14;
                                                    obj = obj5;
                                                    arrayList7 = arrayList8;
                                                    i10 = i11;
                                                    b11 = f11;
                                                    size5 = i13;
                                                    b10 = 1;
                                                }
                                            } else {
                                                hashMap = hashMap;
                                                i4 = i4;
                                            }
                                        }
                                        arrayList7 = arrayList8;
                                        i10 = i11;
                                        b11 = f11;
                                        r1 = r1;
                                        obj = obj;
                                        b10 = 1;
                                    } else {
                                        b10 = b12;
                                        hashMap = hashMap;
                                        i4 = i4;
                                        obj = obj;
                                        arrayList7 = arrayList8;
                                        i10 = i11;
                                        b11 = f11;
                                    }
                                }
                                r15 r15Var2 = obj;
                                i2 = i4;
                                float f14 = 1.0f;
                                HashMap hashMap3 = hashMap;
                                j4c j4cVar2 = this;
                                Paint paint3 = new Paint(1);
                                paint3.setStyle(Paint.Style.STROKE);
                                if ("round".equals(c4)) {
                                    cap = Paint.Cap.ROUND;
                                } else if ("square".equals(c4)) {
                                    cap = Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.BUTT;
                                }
                                paint3.setStrokeCap(cap);
                                if ("round".equals(c5)) {
                                    join = Paint.Join.ROUND;
                                } else if ("bevel".equals(c5)) {
                                    join = Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.MITER;
                                }
                                paint3.setStrokeJoin(join);
                                int size6 = arrayList6.size();
                                int i15 = 0;
                                while (i15 < size6) {
                                    Object obj6 = arrayList6.get(i15);
                                    i15++;
                                    Long l = (Long) obj6;
                                    float intBitsToFloat = Float.intBitsToFloat((int) l.longValue()) * j4cVar2.c;
                                    paint3.setColor((int) (l.longValue() >>> 32));
                                    paint3.setStrokeWidth(intBitsToFloat);
                                    if (c instanceof List) {
                                        List list = (List) c;
                                        if (list.size() >= 2) {
                                            if (list.size() % 2 == 0) {
                                                size = list.size();
                                            } else {
                                                size = list.size() << 1;
                                            }
                                            float[] fArr2 = new float[size];
                                            int i16 = 0;
                                            while (i16 < size) {
                                                fArr2[i16] = Math.max(0.5f, mqb.f(list.get(i16 % list.size()), f14) * intBitsToFloat);
                                                i16++;
                                                f14 = 1.0f;
                                            }
                                            paint3.setPathEffect(new DashPathEffect(fArr2, 0.0f));
                                            canvas.drawPath((Path) hashMap3.get(l), paint3);
                                            f14 = 1.0f;
                                            j4cVar2 = this;
                                        }
                                    }
                                    paint3.setPathEffect(null);
                                    canvas.drawPath((Path) hashMap3.get(l), paint3);
                                    f14 = 1.0f;
                                    j4cVar2 = this;
                                }
                                j4cVar = this;
                                r15Var = r15Var2;
                            }
                        } else {
                            r15 r15Var3 = obj;
                            arrayList = arrayList2;
                            i = size2;
                            i2 = i4;
                            float c6 = h4cVar.c(hrcVar.b);
                            float a3 = h4cVar.a();
                            float b14 = h4cVar.b();
                            HashMap hashMap4 = new HashMap();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = hrcVar.e;
                            int size7 = arrayList10.size();
                            int i17 = 0;
                            while (i17 < size7) {
                                int i18 = i17 + 1;
                                grc grcVar3 = (grc) arrayList10.get(i17);
                                if (grcVar3.c == 3) {
                                    r15 r15Var4 = r15Var3;
                                    if (e(r1, grcVar3, r15Var4)) {
                                        int i19 = i(r1.b("fill-opacity", r15Var4, 1.0f), r1.a("fill-color", r15Var4, -16777216));
                                        if ((i19 >>> 24) != 0) {
                                            Path path3 = (Path) hashMap4.get(Integer.valueOf(i19));
                                            if (path3 == null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                path3 = new Path();
                                            }
                                            Path path4 = path3;
                                            float f15 = c6;
                                            if (a(grcVar3, f15, a3, b14, path4) != null && z) {
                                                hashMap4.put(Integer.valueOf(i19), path4);
                                                arrayList9.add(Integer.valueOf(i19));
                                            }
                                            c6 = f15;
                                        }
                                    }
                                    i17 = i18;
                                    r15Var3 = r15Var4;
                                } else {
                                    c6 = c6;
                                    i17 = i18;
                                }
                            }
                            j4cVar = this;
                            r15Var = r15Var3;
                            Paint paint4 = new Paint(1);
                            paint4.setStyle(Paint.Style.FILL);
                            int size8 = arrayList9.size();
                            int i20 = 0;
                            while (i20 < size8) {
                                Object obj7 = arrayList9.get(i20);
                                i20++;
                                Integer num = (Integer) obj7;
                                paint4.setColor(num.intValue());
                                canvas.drawPath((Path) hashMap4.get(num), paint4);
                            }
                        }
                        obj = r15Var;
                        arrayList2 = arrayList;
                        i3 = i2;
                        size2 = i;
                        b = 3;
                        b2 = 2;
                        b3 = 1;
                    }
                }
                arrayList = arrayList2;
                i = size2;
                i2 = i4;
                r15Var = obj;
                obj = r15Var;
                arrayList2 = arrayList;
                i3 = i2;
                size2 = i;
                b = 3;
                b2 = 2;
                b3 = 1;
            }
        }
        long nanoTime = System.nanoTime();
        j4cVar.c(canvas, h4cVar, iArr);
        long nanoTime2 = System.nanoTime();
        synchronized (j4cVar.h) {
            long[] jArr = j4cVar.h;
            jArr[0] = jArr[0] + 1;
            jArr[1] = (j2 - j) + jArr[1];
            jArr[2] = (nanoTime - j2) + jArr[2];
            jArr[3] = (nanoTime2 - nanoTime) + jArr[3];
        }
    }

    public final void c(android.graphics.Canvas r64, defpackage.h4c r65, int[] r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4c.c(android.graphics.Canvas, h4c, int[]):void");
    }

    public final int d() {
        ?? obj = new Object();
        ArrayList arrayList = this.b.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            gs6 gs6Var = (gs6) obj2;
            if (gs6Var.a == 0 && gs6Var.f) {
                return gs6Var.a("background-color", obj, -1);
            }
        }
        return -1;
    }

    public final Bitmap g(int i, int i2, int i3) {
        long nanoTime = System.nanoTime();
        h4c h4cVar = new h4c(this, i, i2, i3);
        h4cVar.j = h(h4cVar.e, h4cVar.f, h4cVar.g);
        long nanoTime2 = System.nanoTime();
        int i4 = this.d;
        Bitmap createBitmap = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
        b(new Canvas(createBitmap), h4cVar, nanoTime, nanoTime2, null);
        return createBitmap;
    }

    public final irc h(int i, int i2, int i3) {
        Object obj;
        irc a;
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
                irc ircVar = (irc) this.e.get(Long.valueOf(j));
                irc ircVar2 = null;
                if (ircVar != null) {
                    if (ircVar.a.isEmpty()) {
                        ircVar = null;
                    }
                    synchronized (this.g) {
                        this.g.remove(Long.valueOf(j));
                    }
                    return ircVar;
                }
                byte[] p = this.a.p(i, i2, i3);
                if (p == null) {
                    a = new irc();
                } else {
                    a = irc.a(p);
                }
                this.e.put(Long.valueOf(j), a);
                if (!a.a.isEmpty()) {
                    ircVar2 = a;
                }
                synchronized (this.g) {
                    this.g.remove(Long.valueOf(j));
                }
                return ircVar2;
            }
        } catch (Throwable th) {
            synchronized (this.g) {
                this.g.remove(Long.valueOf(j));
                throw th;
            }
        }
    }
}
