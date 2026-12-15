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
public final class cza {
    public static cza l;
    public final rr3 a = new rr3("SpoilerEffectBitmapFactory", 3);
    public final qd[] b = new qd[zya.C.length];
    public final bza[] c = new bza[2];
    public int d = 0;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;

    public cza() {
        float f;
        if (doa.o() == 2) {
            f = 150.0f;
        } else {
            f = 100.0f;
        }
        int M = bm.M(f);
        Point point = bm.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < bm.M(80.0f) ? bm.M(80.0f) : min;
        int i = 0;
        while (true) {
            qd[] qdVarArr = this.b;
            if (i < qdVarArr.length) {
                qd qdVar = new qd((byte) 17, false);
                qdVar.c = new float[64];
                qdVar.b = 0;
                qdVarArr[i] = qdVar;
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
        vya vyaVar;
        fed fedVar;
        int i7;
        int i8;
        boolean z;
        cza czaVar = this;
        qd[] qdVarArr = czaVar.b;
        int i9 = 0;
        for (qd qdVar : qdVarArr) {
            qdVar.b = 0;
        }
        int i10 = 0;
        while (true) {
            arrayList = czaVar.i;
            if (i10 >= 100) {
                break;
            }
            zya zyaVar = (zya) arrayList.get(i10);
            float[][] fArr = zya.D;
            int[] iArr2 = zyaVar.f;
            float[] fArr2 = zyaVar.e;
            int length = qdVarArr.length;
            float[] fArr3 = zya.C;
            if (length != fArr3.length) {
                i = i10;
                i2 = i9;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                int min = (int) Math.min(currentTimeMillis - zyaVar.j, 34L);
                zyaVar.j = currentTimeMillis;
                ArrayList arrayList2 = zyaVar.h;
                Stack stack = zyaVar.c;
                int i11 = zyaVar.d;
                int length2 = fArr3.length;
                Rect bounds = zyaVar.getBounds();
                float f = bounds.left;
                float f2 = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                RectF rectF = zyaVar.z;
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
                    vya vyaVar2 = (vya) arrayList2.get(i12);
                    float f9 = width;
                    float[][] fArr4 = fArr;
                    float min2 = Math.min(vyaVar2.g + f7, vyaVar2.f);
                    vyaVar2.g = min2;
                    float f10 = vyaVar2.a;
                    float f11 = vyaVar2.b;
                    if (f10 >= f3 && f10 <= f5 && f11 >= f4 && f11 <= f6) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (min2 < vyaVar2.f && !z) {
                        float f12 = vyaVar2.e * f8;
                        vyaVar2.a = (vyaVar2.c * f12) + f10;
                        vyaVar2.b = (vyaVar2.d * f12) + f11;
                        size = i13;
                    } else {
                        if (stack.size() < i11) {
                            stack.push(vyaVar2);
                        }
                        int i14 = i13 - 1;
                        if (i12 != i14) {
                            arrayList2.set(i12, (vya) arrayList2.get(i14));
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
                            vyaVar = (vya) stack.pop();
                        } else {
                            vyaVar = new Object();
                        }
                        vya vyaVar3 = vyaVar;
                        int i20 = 0;
                        while (true) {
                            fedVar = Utilities.c;
                            i7 = i17;
                            vyaVar3.a = (fedVar.nextFloat() * f13) + f;
                            float nextFloat = (fedVar.nextFloat() * height) + f2;
                            vyaVar3.b = nextFloat;
                            int i21 = i20 + 1;
                            i8 = i19;
                            float f16 = vyaVar3.a;
                            if ((f16 < f3 || f16 > f5 || nextFloat < f4 || nextFloat > f6) && i21 < 4) {
                                i19 = i8;
                                i20 = i21;
                                i17 = i7;
                            }
                        }
                        double d = ((f15 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                        vyaVar3.c = (float) Math.cos(d);
                        vyaVar3.d = (float) Math.sin(d);
                        vyaVar3.g = 0.0f;
                        vyaVar3.f = fedVar.nextInt(2000) + 1000;
                        vyaVar3.e = (f15 * 6.0f) + 4.0f;
                        vyaVar3.h = fedVar.nextInt(length2);
                        arrayList2.add(vyaVar3);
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
                int i23 = zyaVar.x;
                int i24 = 0;
                while (i24 < size2) {
                    vya vyaVar4 = (vya) arrayList2.get(i24);
                    float f17 = vyaVar4.a;
                    float f18 = vyaVar4.b;
                    int i25 = vyaVar4.h;
                    float[] fArr6 = fArr5[i25];
                    int i26 = iArr[i25];
                    int i27 = i26 + 1;
                    if (i27 >= fArr6.length) {
                        i3 = size2;
                    } else {
                        fArr6[i26] = f17;
                        fArr6[i27] = f18;
                        int i28 = i26 + 2;
                        float f19 = zyaVar.b[i25];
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
                    qd qdVar2 = qdVarArr[i30];
                    float[] fArr7 = fArr5[i30];
                    int i31 = iArr[i30];
                    int i32 = qdVar2.b + i31;
                    float[] fArr8 = (float[]) qdVar2.c;
                    if (i32 > fArr8.length) {
                        fArr8 = Arrays.copyOf((float[]) qdVar2.c, Math.max(i32, fArr8.length << 1));
                        qdVar2.c = fArr8;
                    }
                    System.arraycopy(fArr7, 0, fArr8, qdVar2.b, i31);
                    qdVar2.b += i31;
                }
                i2 = 0;
            }
            i10 = i + 1;
            czaVar = this;
            i9 = i2;
        }
        zya zyaVar2 = (zya) arrayList.get(i9);
        zyaVar2.getClass();
        float[] fArr9 = zya.C;
        if (qdVarArr.length == fArr9.length) {
            for (int i33 = 0; i33 < fArr9.length; i33++) {
                qd qdVar3 = qdVarArr[i33];
                Paint paint = zyaVar2.a[i33];
                int i34 = qdVar3.b;
                if (i34 > 0) {
                    canvas.drawPoints((float[]) qdVar3.c, 0, i34, paint);
                }
            }
        }
    }
}
