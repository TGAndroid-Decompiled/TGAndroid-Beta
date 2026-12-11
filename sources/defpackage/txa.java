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
public final class txa {
    public static txa l;
    public final dr3 a = new dr3("SpoilerEffectBitmapFactory", 3);
    public final pd[] b = new pd[qxa.C.length];
    public final sxa[] c = new sxa[2];
    public int d = 0;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;

    public txa() {
        float f;
        if (uma.o() == 2) {
            f = 150.0f;
        } else {
            f = 100.0f;
        }
        int M = am.M(f);
        Point point = am.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < am.M(80.0f) ? am.M(80.0f) : min;
        int i = 0;
        while (true) {
            pd[] pdVarArr = this.b;
            if (i < pdVarArr.length) {
                pd pdVar = new pd((byte) 17, false);
                pdVar.c = new float[64];
                pdVar.b = 0;
                pdVarArr[i] = pdVar;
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
        mxa mxaVar;
        mcd mcdVar;
        int i7;
        int i8;
        boolean z;
        txa txaVar = this;
        pd[] pdVarArr = txaVar.b;
        int i9 = 0;
        for (pd pdVar : pdVarArr) {
            pdVar.b = 0;
        }
        int i10 = 0;
        while (true) {
            arrayList = txaVar.i;
            if (i10 >= 100) {
                break;
            }
            qxa qxaVar = (qxa) arrayList.get(i10);
            float[][] fArr = qxa.D;
            int[] iArr2 = qxaVar.f;
            float[] fArr2 = qxaVar.e;
            int length = pdVarArr.length;
            float[] fArr3 = qxa.C;
            if (length != fArr3.length) {
                i = i10;
                i2 = i9;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                int min = (int) Math.min(currentTimeMillis - qxaVar.j, 34L);
                qxaVar.j = currentTimeMillis;
                ArrayList arrayList2 = qxaVar.h;
                Stack stack = qxaVar.c;
                int i11 = qxaVar.d;
                int length2 = fArr3.length;
                Rect bounds = qxaVar.getBounds();
                float f = bounds.left;
                float f2 = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                RectF rectF = qxaVar.z;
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
                    mxa mxaVar2 = (mxa) arrayList2.get(i12);
                    float f9 = width;
                    float[][] fArr4 = fArr;
                    float min2 = Math.min(mxaVar2.g + f7, mxaVar2.f);
                    mxaVar2.g = min2;
                    float f10 = mxaVar2.a;
                    float f11 = mxaVar2.b;
                    if (f10 >= f3 && f10 <= f5 && f11 >= f4 && f11 <= f6) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (min2 < mxaVar2.f && !z) {
                        float f12 = mxaVar2.e * f8;
                        mxaVar2.a = (mxaVar2.c * f12) + f10;
                        mxaVar2.b = (mxaVar2.d * f12) + f11;
                        size = i13;
                    } else {
                        if (stack.size() < i11) {
                            stack.push(mxaVar2);
                        }
                        int i14 = i13 - 1;
                        if (i12 != i14) {
                            arrayList2.set(i12, (mxa) arrayList2.get(i14));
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
                            mxaVar = (mxa) stack.pop();
                        } else {
                            mxaVar = new Object();
                        }
                        mxa mxaVar3 = mxaVar;
                        int i20 = 0;
                        while (true) {
                            mcdVar = Utilities.c;
                            i7 = i17;
                            mxaVar3.a = (mcdVar.nextFloat() * f13) + f;
                            float nextFloat = (mcdVar.nextFloat() * height) + f2;
                            mxaVar3.b = nextFloat;
                            int i21 = i20 + 1;
                            i8 = i19;
                            float f16 = mxaVar3.a;
                            if ((f16 < f3 || f16 > f5 || nextFloat < f4 || nextFloat > f6) && i21 < 4) {
                                i19 = i8;
                                i20 = i21;
                                i17 = i7;
                            }
                        }
                        double d = ((f15 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                        mxaVar3.c = (float) Math.cos(d);
                        mxaVar3.d = (float) Math.sin(d);
                        mxaVar3.g = 0.0f;
                        mxaVar3.f = mcdVar.nextInt(2000) + 1000;
                        mxaVar3.e = (f15 * 6.0f) + 4.0f;
                        mxaVar3.h = mcdVar.nextInt(length2);
                        arrayList2.add(mxaVar3);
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
                int i23 = qxaVar.x;
                int i24 = 0;
                while (i24 < size2) {
                    mxa mxaVar4 = (mxa) arrayList2.get(i24);
                    float f17 = mxaVar4.a;
                    float f18 = mxaVar4.b;
                    int i25 = mxaVar4.h;
                    float[] fArr6 = fArr5[i25];
                    int i26 = iArr[i25];
                    int i27 = i26 + 1;
                    if (i27 >= fArr6.length) {
                        i3 = size2;
                    } else {
                        fArr6[i26] = f17;
                        fArr6[i27] = f18;
                        int i28 = i26 + 2;
                        float f19 = qxaVar.b[i25];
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
                    pd pdVar2 = pdVarArr[i30];
                    float[] fArr7 = fArr5[i30];
                    int i31 = iArr[i30];
                    int i32 = pdVar2.b + i31;
                    float[] fArr8 = (float[]) pdVar2.c;
                    if (i32 > fArr8.length) {
                        fArr8 = Arrays.copyOf((float[]) pdVar2.c, Math.max(i32, fArr8.length << 1));
                        pdVar2.c = fArr8;
                    }
                    System.arraycopy(fArr7, 0, fArr8, pdVar2.b, i31);
                    pdVar2.b += i31;
                }
                i2 = 0;
            }
            i10 = i + 1;
            txaVar = this;
            i9 = i2;
        }
        qxa qxaVar2 = (qxa) arrayList.get(i9);
        qxaVar2.getClass();
        float[] fArr9 = qxa.C;
        if (pdVarArr.length == fArr9.length) {
            for (int i33 = 0; i33 < fArr9.length; i33++) {
                pd pdVar3 = pdVarArr[i33];
                Paint paint = qxaVar2.a[i33];
                int i34 = pdVar3.b;
                if (i34 > 0) {
                    canvas.drawPoints((float[]) pdVar3.c, 0, i34, paint);
                }
            }
        }
    }
}
