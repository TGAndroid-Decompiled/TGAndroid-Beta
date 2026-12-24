package defpackage;
public final class j7a {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public final float[] h = new float[4];
    public float i;

    public final void a(float f, float f2, float[] fArr) {
        float f3 = this.a;
        float f4 = f3 * f;
        float f5 = this.b;
        float f6 = f5 * f2;
        float f7 = this.c;
        float f8 = f * f7;
        float f9 = this.d;
        float f10 = f2 * f9;
        if (f3 > 0.0f) {
            f4 += 2.0f;
        }
        if (f5 > 0.0f) {
            f6 += 2.0f;
        }
        if (f7 < 1.0f) {
            f8 -= 2.0f;
        }
        if (f9 < 1.0f) {
            f10 -= 2.0f;
        }
        float z = xyb.z(f10, f6, f8 - f4, 0.001f);
        fArr[0] = ((f4 + f8) - z) / 2.0f;
        fArr[1] = ((f6 + f10) - z) / 2.0f;
        fArr[2] = z;
    }

    public final boolean b(j7a j7aVar) {
        if (this.a == j7aVar.a && this.b == j7aVar.b && this.c == j7aVar.c && this.d == j7aVar.d && this.e == j7aVar.e && this.f == j7aVar.f && this.g == j7aVar.g && this.i == j7aVar.i) {
            int i = 0;
            while (true) {
                float[] fArr = this.h;
                if (i < fArr.length) {
                    if (fArr[i] != j7aVar.h[i]) {
                        break;
                    }
                    i++;
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(j7a j7aVar) {
        this.a = j7aVar.a;
        this.b = j7aVar.b;
        this.c = j7aVar.c;
        this.d = j7aVar.d;
        this.e = j7aVar.e;
        this.f = j7aVar.f;
        this.g = j7aVar.g;
        float[] fArr = j7aVar.h;
        float[] fArr2 = this.h;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        this.i = j7aVar.i;
    }

    public final void d(float f, float[] fArr) {
        float f2;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                f2 = 1.0f - f;
            } else {
                f2 = 0.0f;
            }
            this.h[i] = (fArr[i] * f) + f2;
        }
    }
}
