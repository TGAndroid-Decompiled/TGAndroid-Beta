package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import org.telegram.messenger.Utilities;
public final class usa {
    public static usa l;
    public final uq3 a = new uq3("SpoilerEffectBitmapFactory", 3);
    public final pe[] b = new pe[ssa.C.length];
    public final xc9[] c = new xc9[2];
    public int d = 0;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;

    public usa() {
        float f;
        if (oia.o() == 2) {
            f = 150.0f;
        } else {
            f = 100.0f;
        }
        int M = pm.M(f);
        Point point = pm.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < pm.M(80.0f) ? pm.M(80.0f) : min;
        int i = 0;
        while (true) {
            pe[] peVarArr = this.b;
            if (i < peVarArr.length) {
                pe peVar = new pe((byte) 18, false);
                peVar.c = new float[64];
                peVar.b = 0;
                peVarArr[i] = peVar;
                i++;
            } else {
                return;
            }
        }
    }

    public final void a(Canvas canvas) {
        ArrayList arrayList;
        int i;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        osa osaVar;
        rcg rcgVar;
        int i7;
        int i8;
        boolean z;
        usa usaVar = this;
        pe[] peVarArr = usaVar.b;
        int i9 = 0;
        for (pe peVar : peVarArr) {
            peVar.b = 0;
        }
        int i10 = 0;
        while (true) {
            arrayList = usaVar.i;
            if (i10 >= 100) {
                break;
            }
            ssa ssaVar = (ssa) arrayList.get(i10);
            float[][] fArr = ssa.D;
            int[] iArr2 = ssaVar.f;
            float[] fArr2 = ssaVar.e;
            int length = peVarArr.length;
            float[] fArr3 = ssa.C;
            if (length != fArr3.length) {
                i = i10;
                i2 = i9;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                int min = (int) Math.min(currentTimeMillis - ssaVar.j, 34L);
                ssaVar.j = currentTimeMillis;
                ArrayList arrayList2 = ssaVar.h;
                Stack stack = ssaVar.c;
                int i11 = ssaVar.d;
                int length2 = fArr3.length;
                Rect bounds = ssaVar.getBounds();
                float f = bounds.left;
                float f2 = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                RectF rectF = ssaVar.z;
                i = i10;
                float f3 = rectF.left;
                float f4 = rectF.top;
                float f5 = rectF.right;
                float f6 = rectF.bottom;
                float f7 = min;
                float f8 = f7 / 500.0f;
                int size = arrayList2.size();
                int i12 = 0;
                while (i12 < size) {
                    int i13 = size;
                    osa osaVar2 = (osa) arrayList2.get(i12);
                    float f9 = width;
                    float[][] fArr4 = fArr;
                    float min2 = Math.min(osaVar2.g + f7, osaVar2.f);
                    osaVar2.g = min2;
                    float f10 = osaVar2.a;
                    float f11 = osaVar2.b;
                    if (f10 >= f3 && f10 <= f5 && f11 >= f4 && f11 <= f6) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (min2 < osaVar2.f && !z) {
                        float f12 = osaVar2.e * f8;
                        osaVar2.a = (osaVar2.c * f12) + f10;
                        osaVar2.b = (osaVar2.d * f12) + f11;
                        size = i13;
                    } else {
                        if (stack.size() < i11) {
                            stack.push(osaVar2);
                        }
                        int i14 = i13 - 1;
                        if (i12 != i14) {
                            arrayList2.set(i12, (osa) arrayList2.get(i14));
                        }
                        arrayList2.remove(i14);
                        size = i13 - 1;
                        i12--;
                    }
                    i12++;
                    width = f9;
                    fArr = fArr4;
                }
                float f13 = width;
                float[][] fArr5 = fArr;
                int size2 = arrayList2.size();
                if (size2 < i11) {
                    int i15 = i11 - size2;
                    int i16 = 14;
                    float f14 = -1.0f;
                    Arrays.fill(fArr2, 0, Math.min(i15, 14), -1.0f);
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < i15) {
                        float f15 = fArr2[i18];
                        if (f15 == f14) {
                            f15 = Utilities.c.nextFloat();
                            fArr2[i18] = f15;
                        }
                        int i19 = i18 + 1;
                        if (i19 == i16) {
                            i19 = 0;
                        }
                        if (!stack.isEmpty()) {
                            osaVar = (osa) stack.pop();
                        } else {
                            osaVar = new Object();
                        }
                        osa osaVar3 = osaVar;
                        int i20 = 0;
                        while (true) {
                            rcgVar = Utilities.c;
                            i7 = i17;
                            osaVar3.a = (rcgVar.nextFloat() * f13) + f;
                            float nextFloat = (rcgVar.nextFloat() * height) + f2;
                            osaVar3.b = nextFloat;
                            int i21 = i20 + 1;
                            i8 = i19;
                            float f16 = osaVar3.a;
                            if ((f16 < f3 || f16 > f5 || nextFloat < f4 || nextFloat > f6) && i21 < 4) {
                                i19 = i8;
                                i20 = i21;
                                i17 = i7;
                            }
                        }
                        double d = ((f15 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                        osaVar3.c = (float) Math.cos(d);
                        osaVar3.d = (float) Math.sin(d);
                        osaVar3.g = 0.0f;
                        osaVar3.f = rcgVar.nextInt(2000) + 1000;
                        osaVar3.e = (f15 * 6.0f) + 4.0f;
                        osaVar3.h = rcgVar.nextInt(length2);
                        arrayList2.add(osaVar3);
                        i17 = i7 + 1;
                        i18 = i8;
                        iArr2 = iArr2;
                        i16 = 14;
                        f14 = -1.0f;
                    }
                    iArr = iArr2;
                    size2 = arrayList2.size();
                } else {
                    iArr = iArr2;
                }
                for (int i22 = 0; i22 < length2; i22++) {
                    iArr[i22] = 0;
                }
                int i23 = ssaVar.x;
                int i24 = 0;
                while (i24 < size2) {
                    osa osaVar4 = (osa) arrayList2.get(i24);
                    float f17 = osaVar4.a;
                    float f18 = osaVar4.b;
                    int i25 = osaVar4.h;
                    float[] fArr6 = fArr5[i25];
                    int i26 = iArr[i25];
                    int i27 = i26 + 1;
                    if (i27 >= fArr6.length) {
                        i3 = size2;
                    } else {
                        fArr6[i26] = f17;
                        fArr6[i27] = f18;
                        int i28 = i26 + 2;
                        float f19 = ssaVar.b[i25];
                        if (f17 < f19 && (i6 = i26 + 3) < fArr6.length) {
                            fArr6[i28] = i23 + f17;
                            fArr6[i6] = f18;
                            i28 = i26 + 4;
                        }
                        float f20 = i23;
                        float f21 = f20 - f19;
                        if (f17 > f21) {
                            int i29 = i28 + 1;
                            i3 = size2;
                            if (i29 < fArr6.length) {
                                fArr6[i28] = f17 - f20;
                                fArr6[i29] = f18;
                                i28 += 2;
                            }
                        } else {
                            i3 = size2;
                        }
                        if (f18 < f19 && (i5 = i28 + 1) < fArr6.length) {
                            fArr6[i28] = f17;
                            fArr6[i5] = f18 + f20;
                            i28 += 2;
                        }
                        if (f18 > f21 && (i4 = i28 + 1) < fArr6.length) {
                            fArr6[i28] = f17;
                            fArr6[i4] = f18 - f20;
                            i28 += 2;
                        }
                        iArr[i25] = i28;
                    }
                    i24++;
                    size2 = i3;
                }
                for (int i30 = 0; i30 < length2; i30++) {
                    pe peVar2 = peVarArr[i30];
                    float[] fArr7 = fArr5[i30];
                    int i31 = iArr[i30];
                    int i32 = peVar2.b + i31;
                    float[] fArr8 = (float[]) peVar2.c;
                    if (i32 > fArr8.length) {
                        fArr8 = Arrays.copyOf((float[]) peVar2.c, Math.max(i32, fArr8.length << 1));
                        peVar2.c = fArr8;
                    }
                    System.arraycopy(fArr7, 0, fArr8, peVar2.b, i31);
                    peVar2.b += i31;
                }
                i2 = 0;
            }
            i10 = i + 1;
            usaVar = this;
            i9 = i2;
        }
        ssa ssaVar2 = (ssa) arrayList.get(i9);
        ssaVar2.getClass();
        float[] fArr9 = ssa.C;
        if (peVarArr.length == fArr9.length) {
            for (int i33 = 0; i33 < fArr9.length; i33++) {
                pe peVar3 = peVarArr[i33];
                Paint paint = ssaVar2.a[i33];
                int i34 = peVar3.b;
                if (i34 > 0) {
                    canvas.drawPoints((float[]) peVar3.c, 0, i34, paint);
                }
            }
        }
    }
}
