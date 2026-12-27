package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.StaticLayout;
import java.util.ArrayList;
import java.util.Stack;
public final class hra {
    public final zn1 a;
    public StaticLayout b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean j;
    public wn k;
    public int n;
    public int o;
    public final ArrayList h = new ArrayList();
    public final Stack i = new Stack();
    private final Path l = new Path();
    public boolean m = true;
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final RectF r = new RectF();

    public hra(zn1 zn1Var) {
        this.a = zn1Var;
    }

    public final boolean a(int i, int i2) {
        int lineCount;
        RectF rectF;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList2;
        float f;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (!this.m) {
            return false;
        }
        this.m = false;
        this.n = i;
        this.o = 0;
        int M = an.M(4.0f);
        StaticLayout staticLayout = this.b;
        ArrayList arrayList3 = this.p;
        arrayList3.clear();
        if (staticLayout == null) {
            lineCount = 0;
        } else {
            lineCount = staticLayout.getLineCount();
        }
        int M2 = an.M(11.0f);
        int M3 = an.M(8.0f);
        int i18 = 0;
        for (int i19 = 0; i19 < lineCount; i19 = qz6.f(i18, i19, 1, arrayList3)) {
            int ceil = (int) Math.ceil(staticLayout.getLineWidth(i19));
            if (i19 == 0 || (i17 = i18 - ceil) <= 0 || i17 > (M2 * 1.5f) + M3) {
                i18 = ceil;
            }
        }
        for (int i20 = lineCount - 2; i20 >= 0; i20--) {
            int intValue = ((Integer) arrayList3.get(i20)).intValue();
            int i21 = i18 - intValue;
            if (i21 <= 0 || i21 > (M2 * 1.5f) + M3) {
                i18 = intValue;
            }
            arrayList3.set(i20, Integer.valueOf(i18));
        }
        int M4 = an.M(3.0f);
        int M5 = an.M(6.0f);
        int i22 = M2 - M4;
        ArrayList arrayList4 = this.q;
        arrayList4.clear();
        this.l.reset();
        float f2 = i2;
        this.l.moveTo(f2, M);
        int i23 = 0;
        int i24 = 0;
        while (true) {
            rectF = this.r;
            if (i23 >= lineCount) {
                break;
            }
            float f3 = f2;
            int intValue2 = ((Integer) arrayList3.get(i23)).intValue();
            int lineBottom = staticLayout.getLineBottom(i23);
            StaticLayout staticLayout2 = staticLayout;
            int i25 = lineCount - 1;
            if (i23 < i25) {
                i9 = lineCount;
                i10 = ((Integer) arrayList3.get(i23 + 1)).intValue();
            } else {
                i9 = lineCount;
                i10 = 0;
            }
            int i26 = lineBottom - i24;
            if (i23 == 0 || intValue2 > i18) {
                i26 = an.M(3.0f) + i26;
            }
            if (i23 == i25 || intValue2 > i10) {
                i26 = an.M(3.0f) + i26;
            }
            int i27 = M3;
            float f4 = (intValue2 / 2.0f) + f3;
            if (i23 != i25 && intValue2 < i10 && i23 != 0 && intValue2 < i18) {
                i11 = M5;
            } else {
                i11 = i27;
            }
            if (i23 != 0 && intValue2 <= i18) {
                if (intValue2 < i18) {
                    f = f4;
                    float f5 = f + i22;
                    i12 = M5;
                    i13 = i26;
                    arrayList2 = arrayList3;
                    rectF.set(f5, M, (i11 << 1) + f5, i16 + M);
                    d();
                    this.l.arcTo(rectF, -90.0f, -90.0f);
                } else {
                    arrayList2 = arrayList3;
                    f = f4;
                    i12 = M5;
                    i13 = i26;
                }
            } else {
                arrayList2 = arrayList3;
                f = f4;
                i12 = M5;
                i13 = i26;
                rectF.set((f - M4) - M2, M, f + i22, (M2 << 1) + M);
                d();
                this.l.arcTo(rectF, -90.0f, 90.0f);
            }
            M += i13;
            if (i23 != i25 && intValue2 < i10) {
                M -= an.M(3.0f);
                i14 = i13 - an.M(3.0f);
            } else {
                i14 = i13;
            }
            if (i23 != 0 && intValue2 < i18) {
                M -= an.M(3.0f);
                i14 -= an.M(3.0f);
            }
            arrayList4.add(Integer.valueOf(i14));
            if (i23 != i25 && intValue2 <= i10) {
                if (intValue2 < i10) {
                    float f6 = f + i22;
                    rectF.set(f6, M - i15, (i11 << 1) + f6, M);
                    d();
                    this.l.arcTo(rectF, 180.0f, -90.0f);
                }
            } else {
                rectF.set((f - M4) - M2, M - (M2 << 1), f + i22, M);
                d();
                this.l.arcTo(rectF, 0.0f, 90.0f);
            }
            i23++;
            i18 = intValue2;
            i24 = lineBottom;
            f2 = f3;
            staticLayout = staticLayout2;
            lineCount = i9;
            M3 = i27;
            M5 = i12;
            arrayList3 = arrayList2;
        }
        ArrayList arrayList5 = arrayList3;
        int i28 = M3;
        int i29 = M5;
        int i30 = lineCount - 1;
        int i31 = i30;
        while (i31 >= 0) {
            if (i31 != 0) {
                arrayList = arrayList5;
                i3 = ((Integer) arrayList.get(i31 - 1)).intValue();
            } else {
                arrayList = arrayList5;
                i3 = 0;
            }
            int intValue3 = ((Integer) arrayList.get(i31)).intValue();
            if (i31 != i30) {
                i4 = ((Integer) arrayList.get(i31 + 1)).intValue();
            } else {
                i4 = 0;
            }
            float f7 = i2 - (intValue3 / 2);
            if (i31 != i30 && intValue3 < i4 && i31 != 0 && intValue3 < i3) {
                i5 = i29;
            } else {
                i5 = i28;
            }
            if (i31 != i30 && intValue3 <= i4) {
                if (intValue3 < i4) {
                    float f8 = f7 - i22;
                    arrayList5 = arrayList;
                    i6 = i30;
                    rectF.set(f8 - (i5 << 1), M - i8, f8, M);
                    d();
                    this.l.arcTo(rectF, 90.0f, -90.0f);
                } else {
                    arrayList5 = arrayList;
                    i6 = i30;
                }
            } else {
                arrayList5 = arrayList;
                i6 = i30;
                rectF.set(f7 - i22, M - (M2 << 1), M4 + f7 + M2, M);
                d();
                this.l.arcTo(rectF, 90.0f, 90.0f);
            }
            M -= ((Integer) arrayList4.get(i31)).intValue();
            if (i31 != 0 && intValue3 <= i3) {
                if (intValue3 < i3) {
                    float f9 = f7 - i22;
                    rectF.set(f9 - (i5 << 1), M, f9, i7 + M);
                    d();
                    this.l.arcTo(rectF, 0.0f, -90.0f);
                }
            } else {
                rectF.set(f7 - i22, M, f7 + M4 + M2, (M2 << 1) + M);
                d();
                this.l.arcTo(rectF, 180.0f, 90.0f);
            }
            i31--;
            i30 = i6;
        }
        this.l.close();
        return true;
    }

    public final void b(Canvas canvas, Paint paint, Paint paint2) {
        canvas.drawPath(this.l, paint);
        if (paint2 != null) {
            canvas.drawPath(this.l, paint2);
        }
    }

    public final void c(RectF rectF, float f) {
        this.l.rewind();
        this.l.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.n = (int) rectF.left;
        this.o = (int) Math.ceil(rectF.right);
    }

    public final void d() {
        RectF rectF = this.r;
        this.n = (int) Math.min(this.n, rectF.left);
        this.o = (int) Math.max(this.o, rectF.right);
    }
}
