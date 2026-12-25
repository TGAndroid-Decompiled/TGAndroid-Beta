package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_videomessage;
public final class n6a {
    public final int a;
    public final int b;
    public final int c;
    public final ii0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    public n6a(int r35, int r36, int r37, java.util.ArrayList r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6a.<init>(int, int, int, java.util.ArrayList):void");
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return y50.y(f, f, f, (f5 * f * f * f3) + bxb.C(f5, f4, f, f2));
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

    public static n6a c(TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata, int i, int i2, int i3) {
        ArrayList<TL_videomessage.TL_videoMessageTrackEvent> arrayList;
        if (tL_videoMessageDisplayMetadata != null && (arrayList = tL_videoMessageDisplayMetadata.events) != null && !arrayList.isEmpty() && tL_videoMessageDisplayMetadata.events.size() <= 1024) {
            return new n6a(i, i2, i3, tL_videoMessageDisplayMetadata.events);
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
            float z = pl4.z(1.0f, f4, f7, pl4.z(f4, f2, f6 * 6.0f * f5, bxb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(j6a j6aVar, float[] fArr) {
        j6aVar.f = 0.5f;
        j6aVar.e = 0.5f;
        j6aVar.g = 1.0f;
        j6aVar.d(1.0f, fArr);
        j6aVar.i = 0.0f;
    }

    public static void i(j6a j6aVar, float[] fArr, float[] fArr2, float f) {
        j6aVar.e = fArr[0];
        j6aVar.f = fArr[1];
        j6aVar.g = fArr[2] * 2.0f;
        j6aVar.d(f, fArr2);
        j6aVar.i = 1.0f - f;
    }

    public final void e(long j, k6a k6aVar) {
        float[] fArr = k6aVar.a;
        float[] fArr2 = k6aVar.f;
        float[] fArr3 = k6aVar.g;
        float[] fArr4 = k6aVar.h;
        float[] fArr5 = k6aVar.i;
        float[] fArr6 = k6aVar.j;
        ii0[] ii0VarArr = this.d;
        ii0VarArr[0].e(j, fArr);
        ii0VarArr[1].e(j, fArr2);
        ii0VarArr[2].e(j, fArr3);
        ii0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        ii0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        ii0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        ii0VarArr[6].e(j, fArr5);
        j6a[] j6aVarArr = k6aVar.b;
        j6a j6aVar = j6aVarArr[0];
        j6a j6aVar2 = j6aVarArr[1];
        j6aVar.a = fArr2[0];
        j6aVar.b = fArr2[1];
        j6aVar.c = fArr2[2];
        j6aVar.d = fArr2[3];
        j6aVar2.a = fArr3[0];
        j6aVar2.b = fArr3[1];
        j6aVar2.c = fArr3[2];
        j6aVar2.d = fArr3[3];
        k6aVar.e = 0;
        if (f <= 0.0f) {
            f(j6aVar, fArr);
            j6aVar2.g = 0.0f;
            k6aVar.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = pl4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = pl4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = pl4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = pl4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(j6aVar, fArr);
            i(j6aVar2, fArr6, fArr, 0.0f);
            k6aVar.a(1.0f, 0);
            if (f3 > 0.001f) {
                k6aVar.a(f, 1);
            }
        } else if (f2 >= 0.999f) {
            f(j6aVar2, fArr);
            i(j6aVar, fArr6, fArr, 0.0f);
            k6aVar.a(1.0f, 1);
            if (f3 > 0.001f) {
                k6aVar.a(1.0f, 0);
            }
        } else {
            float[] fArr7 = k6aVar.k;
            float[] fArr8 = k6aVar.l;
            glf.e(f2, z3, z4, f6, fArr7, fArr8);
            i(j6aVar2, fArr7, fArr, f2);
            i(j6aVar, fArr8, fArr, 1.0f - f2);
            float f7 = glf.f(f2);
            if (f7 > 0.0f) {
                k6aVar.a(1.0f, 1);
            }
            k6aVar.a(1.0f, 0);
            if (f7 < 1.0f) {
                k6aVar.a(1.0f - f7, 1);
            }
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack, float[] fArr) {
        TL_videomessage.TL_rect tL_rect;
        int i;
        int i2;
        if (tL_videoMessageMappedTrack != null && (tL_rect = tL_videoMessageMappedTrack.rect) != null && tL_rect.w > 0 && tL_rect.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(tL_rect.x / f);
            fArr[1] = b(tL_videoMessageMappedTrack.rect.y / f2);
            TL_videomessage.TL_rect tL_rect2 = tL_videoMessageMappedTrack.rect;
            fArr[2] = b(((float) (tL_rect2.x + tL_rect2.w)) / f);
            TL_videomessage.TL_rect tL_rect3 = tL_videoMessageMappedTrack.rect;
            float b = b(((float) (tL_rect3.y + tL_rect3.h)) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
