package defpackage;

import java.util.ArrayList;
public final class st9 {
    public final int a;
    public final int b;
    public final int c;
    public final gh0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    public st9(int r35, int r36, int r37, java.util.ArrayList r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st9.<init>(int, int, int, java.util.ArrayList):void");
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return c50.y(f, f, f, (f5 * f * f * f3) + loa.C(f5, f4, f, f2));
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static st9 c(tad tadVar, int i, int i2, int i3) {
        ArrayList<wad> arrayList;
        if (tadVar != null && (arrayList = tadVar.events) != null && !arrayList.isEmpty() && tadVar.events.size() <= 1024) {
            return new st9(i, i2, i3, tadVar.events);
        }
        return null;
    }

    public static float d(float f, float f2, float f3, float f4) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f5 = f;
        for (int i = 0; i < 8; i++) {
            float a = a(f5, f2, f4) - f;
            float f6 = 1.0f - f5;
            float f7 = 3.0f * f5 * f5;
            float A = of4.A(1.0f, f4, f7, of4.A(f4, f2, f6 * 6.0f * f5, loa.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || A == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / A)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(ot9 ot9Var, float[] fArr) {
        ot9Var.f = 0.5f;
        ot9Var.e = 0.5f;
        ot9Var.g = 1.0f;
        ot9Var.d(1.0f, fArr);
        ot9Var.i = 0.0f;
    }

    public static void i(ot9 ot9Var, float[] fArr, float[] fArr2, float f) {
        ot9Var.e = fArr[0];
        ot9Var.f = fArr[1];
        ot9Var.g = fArr[2] * 2.0f;
        ot9Var.d(f, fArr2);
        ot9Var.i = 1.0f - f;
    }

    public final void e(long j, pt9 pt9Var) {
        float[] fArr = pt9Var.a;
        float[] fArr2 = pt9Var.f;
        float[] fArr3 = pt9Var.g;
        float[] fArr4 = pt9Var.h;
        float[] fArr5 = pt9Var.i;
        float[] fArr6 = pt9Var.j;
        gh0[] gh0VarArr = this.d;
        gh0VarArr[0].e(j, fArr);
        gh0VarArr[1].e(j, fArr2);
        gh0VarArr[2].e(j, fArr3);
        gh0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        gh0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        gh0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        gh0VarArr[6].e(j, fArr5);
        ot9[] ot9VarArr = pt9Var.b;
        ot9 ot9Var = ot9VarArr[0];
        ot9 ot9Var2 = ot9VarArr[1];
        ot9Var.a = fArr2[0];
        ot9Var.b = fArr2[1];
        ot9Var.c = fArr2[2];
        ot9Var.d = fArr2[3];
        ot9Var2.a = fArr3[0];
        ot9Var2.b = fArr3[1];
        ot9Var2.c = fArr3[2];
        ot9Var2.d = fArr3[3];
        pt9Var.e = 0;
        if (f <= 0.0f) {
            f(ot9Var, fArr);
            ot9Var2.g = 0.0f;
            pt9Var.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float A = of4.A(f4, 0.5f, 0.6818182f, 0.5f);
        float A2 = of4.A(f5, 0.5f, 0.6818182f, 0.5f);
        float A3 = of4.A(f4, A, f3, A);
        fArr6[0] = A3;
        float A4 = of4.A(f5, A2, f3, A2);
        fArr6[1] = A4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(ot9Var, fArr);
            i(ot9Var2, fArr6, fArr, 0.0f);
            pt9Var.a(1.0f, 0);
            if (f3 > 0.001f) {
                pt9Var.a(f, 1);
            }
        } else if (f2 >= 0.999f) {
            f(ot9Var2, fArr);
            i(ot9Var, fArr6, fArr, 0.0f);
            pt9Var.a(1.0f, 1);
            if (f3 > 0.001f) {
                pt9Var.a(1.0f, 0);
            }
        } else {
            float[] fArr7 = pt9Var.k;
            float[] fArr8 = pt9Var.l;
            e8i.e(f2, A3, A4, f6, fArr7, fArr8);
            i(ot9Var2, fArr7, fArr, f2);
            i(ot9Var, fArr8, fArr, 1.0f - f2);
            float f7 = e8i.f(f2);
            if (f7 > 0.0f) {
                pt9Var.a(1.0f, 1);
            }
            pt9Var.a(1.0f, 0);
            if (f7 < 1.0f) {
                pt9Var.a(1.0f - f7, 1);
            }
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(uad uadVar, float[] fArr) {
        hrc hrcVar;
        int i;
        int i2;
        if (uadVar != null && (hrcVar = uadVar.rect) != null && hrcVar.w > 0 && hrcVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(hrcVar.x / f);
            fArr[1] = b(uadVar.rect.y / f2);
            hrc hrcVar2 = uadVar.rect;
            fArr[2] = b(((float) (hrcVar2.x + hrcVar2.w)) / f);
            hrc hrcVar3 = uadVar.rect;
            float b = b(((float) (hrcVar3.y + hrcVar3.h)) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
