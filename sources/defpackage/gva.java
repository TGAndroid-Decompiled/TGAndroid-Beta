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
public final class gva {
    public static gva q;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;
    public boolean l;
    public boolean p;
    public final vq3 a = new vq3("SpoilerEffectBitmapFactory", 3);
    public final ld[] b = new ld[eva.C.length];
    public final dm4[] c = new dm4[2];
    public int d = 0;
    public final Rect m = new Rect();
    public final au4 n = new au4(this, (byte) 4);
    public final Rect o = new Rect();

    public gva() {
        float f;
        if (lka.o() == 2) {
            f = 150.0f;
        } else {
            f = 100.0f;
        }
        int M = ol.M(f);
        Point point = ol.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < ol.M(80.0f) ? ol.M(80.0f) : min;
        int i = 0;
        while (true) {
            ld[] ldVarArr = this.b;
            if (i < ldVarArr.length) {
                ld ldVar = new ld((byte) 17, false);
                ldVar.c = new float[64];
                ldVar.b = 0;
                ldVarArr[i] = ldVar;
                i++;
            } else {
                return;
            }
        }
    }

    public final void a(Canvas canvas, Rect rect) {
        ArrayList arrayList;
        int i;
        float[][] fArr;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        ava avaVar;
        gad gadVar;
        float f;
        int i6;
        boolean z;
        gva gvaVar = this;
        Rect rect2 = rect;
        ld[] ldVarArr = gvaVar.b;
        int i7 = 0;
        for (ld ldVar : ldVarArr) {
            ldVar.b = 0;
        }
        int i8 = 0;
        while (true) {
            arrayList = gvaVar.i;
            if (i8 >= 100) {
                break;
            }
            eva evaVar = (eva) arrayList.get(i8);
            if (Rect.intersects(evaVar.getBounds(), rect2)) {
                float[][] fArr2 = eva.D;
                int[] iArr2 = evaVar.f;
                float[] fArr3 = evaVar.e;
                int length = ldVarArr.length;
                float[] fArr4 = eva.C;
                if (length == fArr4.length) {
                    long currentTimeMillis = System.currentTimeMillis();
                    evaVar.j = currentTimeMillis;
                    ArrayList arrayList2 = evaVar.h;
                    Stack stack = evaVar.c;
                    int i9 = evaVar.d;
                    int length2 = fArr4.length;
                    Rect bounds = evaVar.getBounds();
                    float f2 = bounds.left;
                    float f3 = bounds.top;
                    float width = bounds.width();
                    float height = bounds.height();
                    RectF rectF = evaVar.z;
                    i = i8;
                    float f4 = rectF.left;
                    float f5 = rectF.top;
                    float f6 = rectF.right;
                    float f7 = rectF.bottom;
                    float O = ol.O(1.0f);
                    float f8 = rect2.left - O;
                    float f9 = rect2.top - O;
                    float f10 = rect2.right + O;
                    float f11 = rect2.bottom + O;
                    float min = (int) Math.min(currentTimeMillis - evaVar.j, 34L);
                    float f12 = min / 500.0f;
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        int i11 = size;
                        ava avaVar2 = (ava) arrayList2.get(i10);
                        float f13 = f6;
                        float f14 = min;
                        float min2 = Math.min(avaVar2.g + min, avaVar2.f);
                        avaVar2.g = min2;
                        float f15 = avaVar2.a;
                        float f16 = avaVar2.b;
                        if (f15 >= f4 && f15 <= f13 && f16 >= f5 && f16 <= f7) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (min2 < avaVar2.f && !z) {
                            float f17 = avaVar2.e * f12;
                            avaVar2.a = (avaVar2.c * f17) + f15;
                            avaVar2.b = (avaVar2.d * f17) + f16;
                            size = i11;
                        } else {
                            if (stack.size() < i9) {
                                stack.push(avaVar2);
                            }
                            int i12 = i11 - 1;
                            if (i10 != i12) {
                                arrayList2.set(i10, (ava) arrayList2.get(i12));
                            }
                            arrayList2.remove(i12);
                            size = i11 - 1;
                            i10--;
                        }
                        i10++;
                        f6 = f13;
                        min = f14;
                    }
                    float f18 = f6;
                    int size2 = arrayList2.size();
                    if (size2 < i9) {
                        int i13 = i9 - size2;
                        int i14 = 14;
                        float f19 = -1.0f;
                        Arrays.fill(fArr3, 0, Math.min(i13, 14), -1.0f);
                        float f20 = f3;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < i13) {
                            float f21 = fArr3[i16];
                            if (f21 == f19) {
                                f21 = Utilities.c.nextFloat();
                                fArr3[i16] = f21;
                            }
                            float f22 = f21;
                            int i17 = i16 + 1;
                            if (i17 == i14) {
                                i16 = 0;
                            } else {
                                i16 = i17;
                            }
                            if (!stack.isEmpty()) {
                                avaVar = (ava) stack.pop();
                            } else {
                                avaVar = new Object();
                            }
                            int i18 = 0;
                            while (true) {
                                gadVar = Utilities.c;
                                f = f20;
                                avaVar.a = (gadVar.nextFloat() * width) + f2;
                                float nextFloat = (gadVar.nextFloat() * height) + f;
                                avaVar.b = nextFloat;
                                int i19 = i18 + 1;
                                i6 = i15;
                                float f23 = avaVar.a;
                                if ((f23 < f4 || f23 > f18 || nextFloat < f5 || nextFloat > f7) && i19 < 4) {
                                    i15 = i6;
                                    i18 = i19;
                                    f20 = f;
                                }
                            }
                            float[][] fArr5 = fArr2;
                            double d = ((f22 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                            avaVar.c = (float) Math.cos(d);
                            avaVar.d = (float) Math.sin(d);
                            avaVar.g = 0.0f;
                            avaVar.f = gadVar.nextInt(2000) + 1000;
                            avaVar.e = (f22 * 6.0f) + 4.0f;
                            avaVar.h = gadVar.nextInt(length2);
                            arrayList2.add(avaVar);
                            i15 = i6 + 1;
                            iArr2 = iArr2;
                            f20 = f;
                            fArr2 = fArr5;
                            i14 = 14;
                            f19 = -1.0f;
                        }
                        fArr = fArr2;
                        iArr = iArr2;
                        size2 = arrayList2.size();
                    } else {
                        fArr = fArr2;
                        iArr = iArr2;
                    }
                    for (int i20 = 0; i20 < length2; i20++) {
                        iArr[i20] = 0;
                    }
                    int i21 = evaVar.x;
                    int i22 = 0;
                    while (i22 < size2) {
                        ava avaVar3 = (ava) arrayList2.get(i22);
                        float f24 = avaVar3.a;
                        float f25 = avaVar3.b;
                        if (f24 >= f8 && f24 <= f10 && f25 >= f9 && f25 <= f11) {
                            int i23 = avaVar3.h;
                            float[] fArr6 = fArr[i23];
                            int i24 = iArr[i23];
                            int i25 = i24 + 1;
                            if (i25 < fArr6.length) {
                                fArr6[i24] = f24;
                                fArr6[i25] = f25;
                                int i26 = i24 + 2;
                                float f26 = evaVar.b[i23];
                                if (f24 < f26 && (i5 = i24 + 3) < fArr6.length) {
                                    fArr6[i26] = i21 + f24;
                                    fArr6[i5] = f25;
                                    i26 = i24 + 4;
                                }
                                float f27 = i21;
                                float f28 = f27 - f26;
                                if (f24 > f28) {
                                    int i27 = i26 + 1;
                                    i2 = size2;
                                    if (i27 < fArr6.length) {
                                        fArr6[i26] = f24 - f27;
                                        fArr6[i27] = f25;
                                        i26 += 2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (f25 < f26 && (i4 = i26 + 1) < fArr6.length) {
                                    fArr6[i26] = f24;
                                    fArr6[i4] = f25 + f27;
                                    i26 += 2;
                                }
                                if (f25 > f28 && (i3 = i26 + 1) < fArr6.length) {
                                    fArr6[i26] = f24;
                                    fArr6[i3] = f25 - f27;
                                    i26 += 2;
                                }
                                iArr[i23] = i26;
                                i22++;
                                size2 = i2;
                            }
                        }
                        i2 = size2;
                        i22++;
                        size2 = i2;
                    }
                    for (int i28 = 0; i28 < length2; i28++) {
                        ld ldVar2 = ldVarArr[i28];
                        float[] fArr7 = fArr[i28];
                        int i29 = iArr[i28];
                        int i30 = ldVar2.b + i29;
                        float[] fArr8 = (float[]) ldVar2.c;
                        if (i30 > fArr8.length) {
                            fArr8 = Arrays.copyOf((float[]) ldVar2.c, Math.max(i30, fArr8.length << 1));
                            ldVar2.c = fArr8;
                        }
                        System.arraycopy(fArr7, 0, fArr8, ldVar2.b, i29);
                        ldVar2.b += i29;
                    }
                    i8 = i + 1;
                    gvaVar = this;
                    rect2 = rect;
                    i7 = 0;
                }
            }
            i = i8;
            i8 = i + 1;
            gvaVar = this;
            rect2 = rect;
            i7 = 0;
        }
        eva evaVar2 = (eva) arrayList.get(i7);
        evaVar2.getClass();
        float[] fArr9 = eva.C;
        if (ldVarArr.length == fArr9.length) {
            for (int i31 = 0; i31 < fArr9.length; i31++) {
                ld ldVar3 = ldVarArr[i31];
                Paint paint = evaVar2.a[i31];
                int i32 = ldVar3.b;
                if (i32 > 0) {
                    canvas.drawPoints((float[]) ldVar3.c, 0, i32, paint);
                }
            }
        }
    }
}
