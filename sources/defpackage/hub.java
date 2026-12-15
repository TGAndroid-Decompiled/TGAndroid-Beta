package defpackage;

import android.os.Handler;
import java.nio.ByteBuffer;
public final class hub extends ng0 {
    public final kv9 i;

    public hub(kv9 kv9Var) {
        this.i = kv9Var;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        float f;
        float f2;
        int i;
        float[] fArr;
        int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return;
        }
        String str = smc.a;
        ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
        kv9 kv9Var = this.i;
        float[] fArr2 = (float[]) kv9Var.d;
        at4 at4Var = (at4) kv9Var.c;
        ByteBuffer byteBuffer2 = (ByteBuffer) kv9Var.e;
        xpc xpcVar = (xpc) kv9Var.f;
        rpc rpcVar = xpcVar.L;
        Handler handler = xpcVar.c0;
        if (rpcVar != null) {
            if (order != w30.a && xpcVar.J) {
                if (rpcVar.j()) {
                    int limit = order.limit();
                    int i2 = 0;
                    if (limit > 8192) {
                        handler.removeCallbacksAndMessages(null);
                        xpcVar.L.v(false, null);
                    } else {
                        byteBuffer2.put(order);
                        int i3 = kv9Var.a + limit;
                        kv9Var.a = i3;
                        if (i3 >= 1024) {
                            byteBuffer2.position(0);
                            for (int i4 = 0; i4 < 1024; i4++) {
                                fArr2[i4] = byteBuffer2.getShort() / 32768.0f;
                            }
                            byteBuffer2.rewind();
                            kv9Var.a = 0;
                            float f3 = 0.0f;
                            if (fArr2.length != 1024) {
                                f = 0.0f;
                                f2 = 1.0f;
                                i = 6;
                            } else {
                                for (int i5 = 0; i5 < 1024; i5++) {
                                    at4Var.a[i5] = fArr2[at4Var.f[i5]];
                                    at4Var.b[i5] = 0.0f;
                                }
                                int i6 = 1;
                                while (i6 < at4Var.a.length) {
                                    float f4 = at4Var.h[i6];
                                    float f5 = at4Var.g[i6];
                                    float f6 = f3;
                                    int i7 = i2;
                                    float f7 = 1.0f;
                                    while (i7 < i6) {
                                        float f8 = f3;
                                        int i8 = i7;
                                        while (true) {
                                            float[] fArr3 = at4Var.a;
                                            if (i8 < fArr3.length) {
                                                int i9 = i8 + i6;
                                                float f9 = fArr3[i9];
                                                float[] fArr4 = at4Var.b;
                                                float f10 = fArr4[i9];
                                                float f11 = (f7 * f9) - (f6 * f10);
                                                float f12 = (f9 * f6) + (f10 * f7);
                                                fArr3[i9] = fArr3[i8] - f11;
                                                fArr4[i9] = fArr4[i8] - f12;
                                                fArr3[i8] = fArr3[i8] + f11;
                                                fArr4[i8] = fArr4[i8] + f12;
                                                i8 += i6 << 1;
                                            }
                                        }
                                        f6 = (f6 * f4) + (f7 * f5);
                                        i7++;
                                        f7 = (f7 * f4) - (f6 * f5);
                                        f3 = f8;
                                    }
                                    i6 <<= 1;
                                    i2 = 0;
                                }
                                f = f3;
                                f2 = 1.0f;
                                i = 6;
                                int i10 = 0;
                                while (true) {
                                    fArr = at4Var.c;
                                    if (i10 >= fArr.length) {
                                        break;
                                    }
                                    float f13 = at4Var.a[i10];
                                    float f14 = at4Var.b[i10];
                                    fArr[i10] = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                                    i10++;
                                }
                                if (at4Var.e == 1) {
                                    int length = fArr.length / at4Var.d.length;
                                    for (int i11 = 0; i11 < at4Var.d.length; i11++) {
                                        float f15 = f;
                                        int i12 = 0;
                                        while (i12 < length) {
                                            int i13 = (i11 * length) + i12;
                                            float[] fArr5 = at4Var.c;
                                            if (i13 < fArr5.length) {
                                                f15 += fArr5[i13];
                                                i12++;
                                            }
                                        }
                                        at4Var.d[i11] = f15 / (i12 + 1);
                                    }
                                }
                            }
                            float f16 = f;
                            for (int i14 = 0; i14 < 1024; i14++) {
                                float f17 = at4Var.a[i14];
                                float f18 = at4Var.b[i14];
                                float sqrt = ((float) Math.sqrt((f18 * f18) + (f17 * f17))) / 30.0f;
                                if (sqrt > f2) {
                                    sqrt = f2;
                                } else if (sqrt < f) {
                                    sqrt = f;
                                }
                                f16 += sqrt * sqrt;
                            }
                            float sqrt2 = (float) Math.sqrt(f16 / 1024.0f);
                            float[] fArr6 = new float[7];
                            fArr6[i] = sqrt2;
                            if (sqrt2 < 0.4f) {
                                for (int i15 = 0; i15 < 7; i15++) {
                                    fArr6[i15] = f;
                                }
                            } else {
                                int i16 = 0;
                                for (int i17 = i; i16 < i17; i17 = 6) {
                                    int i18 = 170 * i16;
                                    float f19 = at4Var.a[i18];
                                    float f20 = at4Var.b[i18];
                                    float sqrt3 = (float) (Math.sqrt((f20 * f20) + (f19 * f19)) / 30.0d);
                                    fArr6[i16] = sqrt3;
                                    if (sqrt3 > f2) {
                                        fArr6[i16] = f2;
                                    } else if (sqrt3 < f) {
                                        fArr6[i16] = f;
                                    }
                                    i16++;
                                }
                            }
                            if (System.currentTimeMillis() - kv9Var.b >= 64) {
                                kv9Var.b = System.currentTimeMillis();
                                handler.postDelayed(new hlc(kv9Var, fArr6, (byte) 12), 130L);
                            }
                        }
                    }
                }
            } else {
                handler.postDelayed(new tlc(kv9Var, (byte) 6), 80L);
            }
        }
        l(remaining).put(byteBuffer).flip();
    }

    @Override
    public final void i() {
        m();
    }

    @Override
    public final void j() {
        m();
    }

    @Override
    public final void k() {
        m();
    }

    public final void m() {
        if (isActive()) {
            int i = this.b.a;
        }
    }

    @Override
    public final s30 h(s30 s30Var) {
        return s30Var;
    }
}
