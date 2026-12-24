package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_videomessage;
public final class n7a {
    public final int a;
    public final int b;
    public final int c;
    public final ii0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    public n7a(int r35, int r36, int r37, java.util.ArrayList r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n7a.<init>(int, int, int, java.util.ArrayList):void");
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return y50.y(f, f, f, (f5 * f * f * f3) + xyb.C(f5, f4, f, f2));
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

    public static n7a c(TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata, int i, int i2, int i3) {
        ArrayList<TL_videomessage.TL_videoMessageTrackEvent> arrayList;
        if (tL_videoMessageDisplayMetadata != null && (arrayList = tL_videoMessageDisplayMetadata.events) != null && !arrayList.isEmpty() && tL_videoMessageDisplayMetadata.events.size() <= 1024) {
            return new n7a(i, i2, i3, tL_videoMessageDisplayMetadata.events);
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
            float z = rl4.z(1.0f, f4, f7, rl4.z(f4, f2, f6 * 6.0f * f5, xyb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(j7a j7aVar, float[] fArr) {
        j7aVar.f = 0.5f;
        j7aVar.e = 0.5f;
        j7aVar.g = 1.0f;
        j7aVar.d(1.0f, fArr);
        j7aVar.i = 0.0f;
    }

    public static void i(j7a j7aVar, float[] fArr, float[] fArr2, float f) {
        j7aVar.e = fArr[0];
        j7aVar.f = fArr[1];
        j7aVar.g = fArr[2] * 2.0f;
        j7aVar.d(f, fArr2);
        j7aVar.i = 1.0f - f;
    }

    public final void e(long j, k7a k7aVar) {
        float[] fArr = k7aVar.a;
        float[] fArr2 = k7aVar.f;
        float[] fArr3 = k7aVar.g;
        float[] fArr4 = k7aVar.h;
        float[] fArr5 = k7aVar.i;
        float[] fArr6 = k7aVar.j;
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
        j7a[] j7aVarArr = k7aVar.b;
        j7a j7aVar = j7aVarArr[0];
        j7a j7aVar2 = j7aVarArr[1];
        j7aVar.a = fArr2[0];
        j7aVar.b = fArr2[1];
        j7aVar.c = fArr2[2];
        j7aVar.d = fArr2[3];
        j7aVar2.a = fArr3[0];
        j7aVar2.b = fArr3[1];
        j7aVar2.c = fArr3[2];
        j7aVar2.d = fArr3[3];
        k7aVar.e = 0;
        if (f <= 0.0f) {
            f(j7aVar, fArr);
            j7aVar2.g = 0.0f;
            k7aVar.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = rl4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = rl4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = rl4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = rl4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(j7aVar, fArr);
            i(j7aVar2, fArr6, fArr, 0.0f);
            k7aVar.a(1.0f, 0);
            if (f3 > 0.001f) {
                k7aVar.a(f, 1);
            }
        } else if (f2 >= 0.999f) {
            f(j7aVar2, fArr);
            i(j7aVar, fArr6, fArr, 0.0f);
            k7aVar.a(1.0f, 1);
            if (f3 > 0.001f) {
                k7aVar.a(1.0f, 0);
            }
        } else {
            float[] fArr7 = k7aVar.k;
            float[] fArr8 = k7aVar.l;
            omf.e(f2, z3, z4, f6, fArr7, fArr8);
            i(j7aVar2, fArr7, fArr, f2);
            i(j7aVar, fArr8, fArr, 1.0f - f2);
            float f7 = omf.f(f2);
            if (f7 > 0.0f) {
                k7aVar.a(1.0f, 1);
            }
            k7aVar.a(1.0f, 0);
            if (f7 < 1.0f) {
                k7aVar.a(1.0f - f7, 1);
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
