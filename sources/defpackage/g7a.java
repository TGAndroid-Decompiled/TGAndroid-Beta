package defpackage;

import java.util.ArrayList;
public final class g7a {
    public final int a;
    public final int b;
    public final int c;
    public final fi0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    public g7a(int r35, int r36, int r37, java.util.ArrayList r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7a.<init>(int, int, int, java.util.ArrayList):void");
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return w50.y(f, f, f, (f5 * f * f * f3) + ayb.C(f5, f4, f, f2));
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

    public static g7a c(dgc dgcVar, int i, int i2, int i3) {
        ArrayList<ggc> arrayList;
        if (dgcVar != null && (arrayList = dgcVar.events) != null && !arrayList.isEmpty() && dgcVar.events.size() <= 1024) {
            return new g7a(i, i2, i3, dgcVar.events);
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
            float z = kl4.z(1.0f, f4, f7, kl4.z(f4, f2, f6 * 6.0f * f5, ayb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(c7a c7aVar, float[] fArr) {
        c7aVar.f = 0.5f;
        c7aVar.e = 0.5f;
        c7aVar.g = 1.0f;
        c7aVar.d(1.0f, fArr);
        c7aVar.i = 0.0f;
    }

    public static void i(c7a c7aVar, float[] fArr, float[] fArr2, float f) {
        c7aVar.e = fArr[0];
        c7aVar.f = fArr[1];
        c7aVar.g = fArr[2] * 2.0f;
        c7aVar.d(f, fArr2);
        c7aVar.i = 1.0f - f;
    }

    public final void e(long j, d7a d7aVar) {
        float[] fArr = d7aVar.a;
        float[] fArr2 = d7aVar.f;
        float[] fArr3 = d7aVar.g;
        float[] fArr4 = d7aVar.h;
        float[] fArr5 = d7aVar.i;
        float[] fArr6 = d7aVar.j;
        fi0[] fi0VarArr = this.d;
        fi0VarArr[0].e(j, fArr);
        fi0VarArr[1].e(j, fArr2);
        fi0VarArr[2].e(j, fArr3);
        fi0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        fi0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        fi0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        fi0VarArr[6].e(j, fArr5);
        c7a[] c7aVarArr = d7aVar.b;
        c7a c7aVar = c7aVarArr[0];
        c7a c7aVar2 = c7aVarArr[1];
        c7aVar.a = fArr2[0];
        c7aVar.b = fArr2[1];
        c7aVar.c = fArr2[2];
        c7aVar.d = fArr2[3];
        c7aVar2.a = fArr3[0];
        c7aVar2.b = fArr3[1];
        c7aVar2.c = fArr3[2];
        c7aVar2.d = fArr3[3];
        d7aVar.e = 0;
        if (f <= 0.0f) {
            f(c7aVar, fArr);
            c7aVar2.g = 0.0f;
            d7aVar.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = kl4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = kl4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = kl4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = kl4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(c7aVar, fArr);
            i(c7aVar2, fArr6, fArr, 0.0f);
            d7aVar.a(1.0f, 0);
            if (f3 > 0.001f) {
                d7aVar.a(f, 1);
            }
        } else if (f2 >= 0.999f) {
            f(c7aVar2, fArr);
            i(c7aVar, fArr6, fArr, 0.0f);
            d7aVar.a(1.0f, 1);
            if (f3 > 0.001f) {
                d7aVar.a(1.0f, 0);
            }
        } else {
            float[] fArr7 = d7aVar.k;
            float[] fArr8 = d7aVar.l;
            v5h.e(f2, z3, z4, f6, fArr7, fArr8);
            i(c7aVar2, fArr7, fArr, f2);
            i(c7aVar, fArr8, fArr, 1.0f - f2);
            float f7 = v5h.f(f2);
            if (f7 > 0.0f) {
                d7aVar.a(1.0f, 1);
            }
            d7aVar.a(1.0f, 0);
            if (f7 < 1.0f) {
                d7aVar.a(1.0f - f7, 1);
            }
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(egc egcVar, float[] fArr) {
        l7c l7cVar;
        int i;
        int i2;
        if (egcVar != null && (l7cVar = egcVar.rect) != null && l7cVar.w > 0 && l7cVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(l7cVar.x / f);
            fArr[1] = b(egcVar.rect.y / f2);
            l7c l7cVar2 = egcVar.rect;
            fArr[2] = b(((float) (l7cVar2.x + l7cVar2.w)) / f);
            l7c l7cVar3 = egcVar.rect;
            float b = b(((float) (l7cVar3.y + l7cVar3.h)) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
