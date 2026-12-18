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
public final class d7b {
    public static d7b l;
    public final ju3 a = new ju3("SpoilerEffectBitmapFactory", 3);
    public final rd[] b = new rd[b7b.C.length];
    public final hsa[] c = new hsa[2];
    public int d = 0;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;

    public d7b() {
        float f;
        if (hwa.o() == 2) {
            f = 150.0f;
        } else {
            f = 100.0f;
        }
        int M = cm.M(f);
        Point point = cm.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < cm.M(80.0f) ? cm.M(80.0f) : min;
        int i = 0;
        while (true) {
            rd[] rdVarArr = this.b;
            if (i < rdVarArr.length) {
                rd rdVar = new rd((byte) 16, false);
                rdVar.c = new float[64];
                rdVar.b = 0;
                rdVarArr[i] = rdVar;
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
        x6b x6bVar;
        dpd dpdVar;
        int i7;
        int i8;
        boolean z;
        d7b d7bVar = this;
        rd[] rdVarArr = d7bVar.b;
        int i9 = 0;
        for (rd rdVar : rdVarArr) {
            rdVar.b = 0;
        }
        int i10 = 0;
        while (true) {
            arrayList = d7bVar.i;
            if (i10 >= 100) {
                break;
            }
            b7b b7bVar = (b7b) arrayList.get(i10);
            float[][] fArr = b7b.D;
            int[] iArr2 = b7bVar.f;
            float[] fArr2 = b7bVar.e;
            int length = rdVarArr.length;
            float[] fArr3 = b7b.C;
            if (length != fArr3.length) {
                i = i10;
                i2 = i9;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                int min = (int) Math.min(currentTimeMillis - b7bVar.j, 34L);
                b7bVar.j = currentTimeMillis;
                ArrayList arrayList2 = b7bVar.h;
                Stack stack = b7bVar.c;
                int i11 = b7bVar.d;
                int length2 = fArr3.length;
                Rect bounds = b7bVar.getBounds();
                float f = bounds.left;
                float f2 = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                RectF rectF = b7bVar.z;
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
                    x6b x6bVar2 = (x6b) arrayList2.get(i12);
                    float f9 = width;
                    float[][] fArr4 = fArr;
                    float min2 = Math.min(x6bVar2.g + f7, x6bVar2.f);
                    x6bVar2.g = min2;
                    float f10 = x6bVar2.a;
                    float f11 = x6bVar2.b;
                    if (f10 >= f3 && f10 <= f5 && f11 >= f4 && f11 <= f6) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (min2 < x6bVar2.f && !z) {
                        float f12 = x6bVar2.e * f8;
                        x6bVar2.a = (x6bVar2.c * f12) + f10;
                        x6bVar2.b = (x6bVar2.d * f12) + f11;
                        size = i13;
                    } else {
                        if (stack.size() < i11) {
                            stack.push(x6bVar2);
                        }
                        int i14 = i13 - 1;
                        if (i12 != i14) {
                            arrayList2.set(i12, (x6b) arrayList2.get(i14));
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
                            x6bVar = (x6b) stack.pop();
                        } else {
                            x6bVar = new Object();
                        }
                        x6b x6bVar3 = x6bVar;
                        int i20 = 0;
                        while (true) {
                            dpdVar = Utilities.c;
                            i7 = i17;
                            x6bVar3.a = (dpdVar.nextFloat() * f13) + f;
                            float nextFloat = (dpdVar.nextFloat() * height) + f2;
                            x6bVar3.b = nextFloat;
                            int i21 = i20 + 1;
                            i8 = i19;
                            float f16 = x6bVar3.a;
                            if ((f16 < f3 || f16 > f5 || nextFloat < f4 || nextFloat > f6) && i21 < 4) {
                                i19 = i8;
                                i20 = i21;
                                i17 = i7;
                            }
                        }
                        double d = ((f15 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                        x6bVar3.c = (float) Math.cos(d);
                        x6bVar3.d = (float) Math.sin(d);
                        x6bVar3.g = 0.0f;
                        x6bVar3.f = dpdVar.nextInt(2000) + 1000;
                        x6bVar3.e = (f15 * 6.0f) + 4.0f;
                        x6bVar3.h = dpdVar.nextInt(length2);
                        arrayList2.add(x6bVar3);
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
                int i23 = b7bVar.x;
                int i24 = 0;
                while (i24 < size2) {
                    x6b x6bVar4 = (x6b) arrayList2.get(i24);
                    float f17 = x6bVar4.a;
                    float f18 = x6bVar4.b;
                    int i25 = x6bVar4.h;
                    float[] fArr6 = fArr5[i25];
                    int i26 = iArr[i25];
                    int i27 = i26 + 1;
                    if (i27 >= fArr6.length) {
                        i3 = size2;
                    } else {
                        fArr6[i26] = f17;
                        fArr6[i27] = f18;
                        int i28 = i26 + 2;
                        float f19 = b7bVar.b[i25];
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
                    rd rdVar2 = rdVarArr[i30];
                    float[] fArr7 = fArr5[i30];
                    int i31 = iArr[i30];
                    int i32 = rdVar2.b + i31;
                    float[] fArr8 = (float[]) rdVar2.c;
                    if (i32 > fArr8.length) {
                        fArr8 = Arrays.copyOf((float[]) rdVar2.c, Math.max(i32, fArr8.length << 1));
                        rdVar2.c = fArr8;
                    }
                    System.arraycopy(fArr7, 0, fArr8, rdVar2.b, i31);
                    rdVar2.b += i31;
                }
                i2 = 0;
            }
            i10 = i + 1;
            d7bVar = this;
            i9 = i2;
        }
        b7b b7bVar2 = (b7b) arrayList.get(i9);
        b7bVar2.getClass();
        float[] fArr9 = b7b.C;
        if (rdVarArr.length == fArr9.length) {
            for (int i33 = 0; i33 < fArr9.length; i33++) {
                rd rdVar3 = rdVarArr[i33];
                Paint paint = b7bVar2.a[i33];
                int i34 = rdVar3.b;
                if (i34 > 0) {
                    canvas.drawPoints((float[]) rdVar3.c, 0, i34, paint);
                }
            }
        }
    }
}
