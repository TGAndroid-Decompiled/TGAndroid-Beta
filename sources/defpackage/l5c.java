package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
public class l5c extends Path {
    public final float[] b;
    public ArrayList c;
    public ArrayList d;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public final int a = bm.M(10.0f);
    public float e = 1.0f;

    public l5c() {
        this.b = r0;
        float M = bm.M(2.0f);
        float[] fArr = {M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    public static int c(ArrayList arrayList) {
        if (arrayList == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) != null) {
                i += ((e5c) arrayList.get(i2)).e;
            }
        }
        return i;
    }

    public final void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, e5c e5cVar) {
        float f9;
        float f10;
        ArrayList arrayList;
        float f11;
        float f12 = f;
        float f13 = f2;
        float f14 = f3;
        if (e5cVar == null) {
            rewind();
            return;
        }
        int i = e5cVar.b;
        gn gnVar = e5cVar.a;
        float f15 = gnVar.f(false, e5cVar.c);
        if (this.e == f5 && Math.abs(this.f - f6) <= 1.0f && Math.abs(this.g - f7) <= 0.01f && Math.abs(this.h - f4) <= 0.1f && Math.abs(this.i - f8) <= 1.0f && Math.abs(this.j - f12) <= 1.0f && Math.abs(this.k - f13) <= 1.0f && Math.abs(this.l - f14) <= 1.0f && (arrayList = this.c) != null && arrayList.size() == 1) {
            ArrayList arrayList2 = this.d;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                f11 = ((Float) this.d.get(0)).floatValue();
            } else {
                f11 = 0.0f;
            }
            if (Math.abs(f11 - f15) <= 0.01f) {
                return;
            }
        }
        ArrayList arrayList3 = this.c;
        if (arrayList3 == null) {
            this.c = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.c.add(Integer.valueOf(i));
        ArrayList arrayList4 = this.d;
        if (arrayList4 == null) {
            this.d = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.d.add(Float.valueOf(f15));
        this.j = f12;
        this.k = f13;
        this.l = f14;
        this.h = f4;
        this.g = f7;
        this.f = f6;
        this.i = f8;
        float f16 = gnVar.f(false, e5cVar.c);
        this.e = f5;
        rewind();
        float round = Math.round(bm.O(3.3333f)) * f5;
        int max = Math.max(0, (int) (((f13 - this.a) - f12) / round));
        int min = Math.min(i - 1, (int) Math.ceil(((f9 + f14) - f12) / round));
        while (max <= min) {
            float f17 = max;
            float M = (f17 * round) + f12 + bm.M(2.0f);
            short s = e5cVar.d[max];
            if (f7 <= 0.0f) {
                f10 = 0.0f;
            } else {
                f10 = (s / f7) * f6 * 0.6f;
            }
            if (f17 < f16 && max + 1 > f16) {
                f10 *= f16 - f17;
            } else if (f17 > f16) {
                f10 = 0.0f;
            }
            if (M < f13 || M > f14) {
                f10 *= f4;
                if (f10 <= 0.0f) {
                    max++;
                    f12 = f;
                    f13 = f2;
                    f14 = f3;
                }
            }
            float max2 = Math.max(f10, bm.V1(bm.O(0.66f), bm.O(1.5f), f4));
            RectF rectF = bm.P;
            rectF.set(M, bm.V1(f8 - max2, xu2.A(f6, max2, 2.0f, f8), f4), bm.O(1.66f) + M, bm.V1(f8, ho4.y(f6, max2, 2.0f, f8), f4));
            addRoundRect(rectF, this.b, Path.Direction.CW);
            max++;
            f12 = f;
            f13 = f2;
            f14 = f3;
        }
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6, ArrayList arrayList) {
        float f7;
        float f8;
        float f9;
        short s;
        float f10;
        int i;
        float f11;
        int i2;
        float f12 = f;
        float f13 = f3;
        if (arrayList != null && !arrayList.isEmpty()) {
            float f14 = 0.0f;
            if (Math.abs(this.f - f4) <= 1.0f && Math.abs(this.g - f5) <= 0.01f && Math.abs(this.h - 0.0f) <= 0.1f && Math.abs(this.i - f6) <= 1.0f && Math.abs(this.j - f12) <= 1.0f && Math.abs(this.k - f2) <= 1.0f && Math.abs(this.l - f13) <= 1.0f) {
                ArrayList arrayList2 = this.c;
                if (arrayList2 != null && arrayList2.size() == arrayList.size()) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        int intValue = ((Integer) arrayList2.get(i3)).intValue();
                        if (arrayList.get(i3) == null) {
                            i2 = 0;
                        } else {
                            i2 = ((e5c) arrayList.get(i3)).b;
                        }
                        if (intValue == i2) {
                        }
                    }
                }
                ArrayList arrayList3 = this.d;
                if (arrayList3 != null && arrayList3.size() == arrayList.size()) {
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        float floatValue = ((Float) arrayList3.get(i4)).floatValue();
                        if (arrayList.get(i4) == null) {
                            f11 = 0.0f;
                        } else {
                            f11 = ((e5c) arrayList.get(i4)).a.f(false, ((e5c) arrayList.get(i4)).c);
                        }
                        if (floatValue != f11) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            ArrayList arrayList4 = this.c;
            if (arrayList4 == null) {
                this.c = new ArrayList();
            } else {
                arrayList4.clear();
            }
            int i5 = 0;
            while (i5 < arrayList.size()) {
                ArrayList arrayList5 = this.c;
                if (arrayList.get(i5) == null) {
                    i = 0;
                } else {
                    i = ((e5c) arrayList.get(i5)).b;
                }
                i5 = ho4.g(i, i5, 1, arrayList5);
            }
            ArrayList arrayList6 = this.d;
            if (arrayList6 == null) {
                this.d = new ArrayList();
            } else {
                arrayList6.clear();
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ArrayList arrayList7 = this.d;
                if (arrayList.get(i6) == null) {
                    f10 = 0.0f;
                } else {
                    f10 = ((e5c) arrayList.get(i6)).a.f(false, ((e5c) arrayList.get(i6)).c);
                }
                arrayList7.add(Float.valueOf(f10));
            }
            this.j = f12;
            this.k = f2;
            this.l = f13;
            this.h = 0.0f;
            this.g = f5;
            this.f = f4;
            this.i = f6;
            ArrayList arrayList8 = this.d;
            rewind();
            float round = Math.round(bm.O(3.3333f));
            int i7 = 0;
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                if (arrayList.get(i8) != null) {
                    i7 = Math.max(i7, ((e5c) arrayList.get(i8)).b);
                }
            }
            int max = Math.max(0, (int) (((f2 - this.a) - f12) / round));
            int min = Math.min(i7 - 1, (int) Math.ceil(((f13 + f7) - f12) / round));
            while (max <= min) {
                float f15 = max;
                float M = (f15 * round) + f12 + bm.M(2.0f);
                float f16 = f14;
                int i9 = 0;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (arrayList.get(i10) != null && max < ((e5c) arrayList.get(i10)).b) {
                        s = ((e5c) arrayList.get(i10)).d[max];
                    } else {
                        s = 0;
                    }
                    if (f15 < ((Float) arrayList8.get(i10)).floatValue() && max + 1 > ((Float) arrayList8.get(i10)).floatValue()) {
                        s = (short) ((((Float) arrayList8.get(i10)).floatValue() - f15) * s);
                    } else if (f15 > ((Float) arrayList8.get(i10)).floatValue()) {
                        s = 0;
                    }
                    i9 += s;
                }
                if (f5 <= f16) {
                    f8 = f16;
                } else {
                    f8 = (i9 / f5) * f4 * 0.6f;
                }
                if (M < f2 || M > f13) {
                    f8 *= f16;
                    if (f8 <= f16) {
                        f9 = f16;
                        max++;
                        f12 = f;
                        f13 = f3;
                        f14 = f9;
                    }
                }
                f9 = f16;
                float max2 = Math.max(f8, bm.V1(bm.O(0.66f), bm.O(1.5f), f9));
                RectF rectF = bm.P;
                rectF.set(M, bm.V1(f6 - max2, xu2.A(f4, max2, 2.0f, f6), f9), bm.O(1.66f) + M, bm.V1(f6, ho4.y(f4, max2, 2.0f, f6), f9));
                addRoundRect(rectF, this.b, Path.Direction.CW);
                max++;
                f12 = f;
                f13 = f3;
                f14 = f9;
            }
            return;
        }
        rewind();
    }
}
